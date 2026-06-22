package mobilehacking.kr.minishop;

import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AdminActivity extends AppCompatActivity {

    private static final String TAG = "MiniShop";
    private static final String PREFS_NAME = "user";
    private static final String STATE_INITIAL_ORIENTATION = "initial_orientation";
    private static final String STATE_VISITED_ALTERNATE = "visited_alternate";
    private static final String STATE_UNLOCKED = "unlocked";

    private Button btnUnlock;
    private int initialOrientation;
    private boolean visitedAlternateOrientation;
    private boolean unlocked;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String role = prefs.getString("role", "user");
        String token = prefs.getString("token", "");

        TextView textRole = findViewById(R.id.textRole);
        TextView textToken = findViewById(R.id.textToken);
        btnUnlock = findViewById(R.id.btnUnlock);

        textRole.setText(getString(R.string.admin_role_label, role));
        textToken.setText(getString(R.string.admin_token_label, token));

        if (savedInstanceState != null) {
            initialOrientation = savedInstanceState.getInt(STATE_INITIAL_ORIENTATION,
                    getResources().getConfiguration().orientation);
            visitedAlternateOrientation = savedInstanceState.getBoolean(STATE_VISITED_ALTERNATE, false);
            unlocked = savedInstanceState.getBoolean(STATE_UNLOCKED, false);
        } else {
            initialOrientation = getResources().getConfiguration().orientation;
        }

        btnUnlock.setEnabled(unlocked);
        btnUnlock.setOnClickListener(v -> {
            FlagSession.collectDynamic();
            Toast.makeText(this, R.string.admin_part_collected, Toast.LENGTH_SHORT).show();
            Log.d(TAG, "Admin flag part collected");
        });
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (unlocked) {
            return;
        }

        int orientation = newConfig.orientation;
        if (orientation == Configuration.ORIENTATION_UNDEFINED) {
            return;
        }

        if (orientation != initialOrientation) {
            visitedAlternateOrientation = true;
            Log.d(TAG, "Orientation changed to alternate: " + orientation);
            return;
        }

        if (visitedAlternateOrientation) {
            unlocked = true;
            btnUnlock.setEnabled(true);
            Log.d(TAG, "Orientation cycle completed - admin unlock enabled");
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(STATE_INITIAL_ORIENTATION, initialOrientation);
        outState.putBoolean(STATE_VISITED_ALTERNATE, visitedAlternateOrientation);
        outState.putBoolean(STATE_UNLOCKED, unlocked);
    }
}
