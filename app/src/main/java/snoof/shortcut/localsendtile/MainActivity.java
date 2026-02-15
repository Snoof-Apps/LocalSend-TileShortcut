package snoof.shortcut.localsendtile;

import android.app.Activity;
import android.app.StatusBarManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Run the "Add Tile" request
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            StatusBarManager statusBarManager = (StatusBarManager) getSystemService(Context.STATUS_BAR_SERVICE);
            ComponentName componentName = new ComponentName(this, LocalSendTileService.class);

            statusBarManager.requestAddTileService(
                    componentName,
                    "LocalSend",
                    Icon.createWithResource(this, R.mipmap.ic_launcher),
                    getMainExecutor(),
                    result -> {
                        // The system shows its own dialog, but we'll add a Toast for confirmation
                        if (result == StatusBarManager.TILE_ADD_REQUEST_RESULT_TILE_ADDED) {
                            Toast.makeText(this, "LocalSend Tile Added!", Toast.LENGTH_SHORT).show();
                        }
                    }
            );

            finish();

        } else {
            Toast.makeText(this, "Please add the tile manually.", Toast.LENGTH_SHORT).show();

            finish();

        }

    }
}