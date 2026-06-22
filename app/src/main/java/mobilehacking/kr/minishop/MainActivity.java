package mobilehacking.kr.minishop;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MiniShop";
    private static final String PREFS_NAME = "user";
    private static final String ENCODED_COUPON = "V0VMQ09NRTIwMzA=";

    private SharedPreferences prefs;
    private TextView textFlag;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String username = prefs.getString("username", "guest");

        TextView textWelcome = findViewById(R.id.textWelcome);
        TextView textBalance = findViewById(R.id.textBalance);
        textFlag = findViewById(R.id.textFlag);
        EditText editCoupon = findViewById(R.id.editCoupon);
        EditText editVipCoupon = findViewById(R.id.editVipCoupon);
        Button btnApplyCoupon = findViewById(R.id.btnApplyCoupon);
        Button btnApplyVipCoupon = findViewById(R.id.btnApplyVipCoupon);
        Button btnAdmin = findViewById(R.id.btnAdmin);

        textWelcome.setText(getString(R.string.main_welcome, username));
        textBalance.setText(getString(R.string.main_balance, "10,000"));
        updateFlagDisplay();

        btnApplyCoupon.setOnClickListener(v -> {
            String input = editCoupon.getText().toString().trim();
            String encoded = Base64.encodeToString(input.getBytes(), Base64.NO_WRAP);

            if (encoded.equals(ENCODED_COUPON)) {
                Log.d(TAG, "Coupon validation success");
                FlagSession.collectStatic();
                updateFlagDisplay();
                Toast.makeText(this, R.string.coupon_success, Toast.LENGTH_SHORT).show();
            } else {
                Log.d(TAG, "Coupon validation failed: " + input);
                Toast.makeText(this, R.string.coupon_invalid, Toast.LENGTH_SHORT).show();
            }
        });

        btnApplyVipCoupon.setOnClickListener(v -> {
            String input = editVipCoupon.getText().toString().trim();

            if (CryptoUtil.validateVipCoupon(input)) {
                Log.d(TAG, "VIP coupon validation success");
                FlagSession.collectVip();
                updateFlagDisplay();
                Toast.makeText(this, R.string.vip_coupon_success, Toast.LENGTH_SHORT).show();
            } else {
                Log.d(TAG, "VIP coupon validation failed: " + input);
                Toast.makeText(this, R.string.vip_coupon_invalid, Toast.LENGTH_SHORT).show();
            }
        });

        btnAdmin.setOnClickListener(v -> {
            String role = prefs.getString("role", "user");
            if ("admin".equals(role)) {
                startActivity(new Intent(this, AdminActivity.class));
            } else {
                Toast.makeText(this, R.string.admin_denied, Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateFlagDisplay();
    }

    private void updateFlagDisplay() {
        textFlag.setText(FlagManager.buildFormattedFlag(this));
    }
}
