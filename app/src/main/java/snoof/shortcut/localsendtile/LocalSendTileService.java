package snoof.shortcut.localsendtile;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import android.widget.Toast;

public class LocalSendTileService extends TileService {

    @Override
    public void onStartListening() {
        super.onStartListening();
        Tile tile = getQsTile();
        if (tile != null) {
            // STATE_INACTIVE makes it look like a standard shortcut (no glow/highlight)
            tile.setState(Tile.STATE_INACTIVE);
            tile.setLabel("LocalSend");
            tile.updateTile();
        }
    }

    @Override
    public void onClick() {
        super.onClick();
        String packageName = "org.localsend.localsend_app";
        PackageManager pm = getPackageManager();
        Intent launchIntent = pm.getLaunchIntentForPackage(packageName);

        if (launchIntent != null) {
            launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, launchIntent,
                        PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
                startActivityAndCollapse(pendingIntent);
            } else {
                launchOldMethod(launchIntent);
            }
        } else {
            Toast.makeText(this, "LocalSend app not found!", Toast.LENGTH_SHORT).show();
        }
    }

    @SuppressWarnings("deprecation")
    @SuppressLint("StartActivityAndCollapseDeprecated")
    private void launchOldMethod(Intent intent) {
        startActivityAndCollapse(intent);
    }
}