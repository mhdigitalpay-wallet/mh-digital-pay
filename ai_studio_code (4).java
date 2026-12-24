package com.mhdigitalpay.wallet;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.mhdigitalpay.wallet.network.ApiClient;
import org.json.JSONObject;

public class DashboardActivity extends AppCompatActivity {
    private TextView tvBalance, tvUserName, tvUserCode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvBalance = findViewById(R.id.tvBalance);
        tvUserName = findViewById(R.id.tvUserName);
        tvUserCode = findViewById(R.id.tvUserCode);

        fetchUserProfile();
    }

    private void fetchUserProfile() {
        ApiClient.get("/customer/me", new ApiClient.ApiCallback() {
            @Override
            public void onSuccess(JSONObject response) {
                JSONObject user = response.optJSONObject("user");
                if (user != null) {
                    tvUserName.setText(user.optString("fullName", "User"));
                    tvUserCode.setText("ID: " + user.optString("userCode", "MH00000"));
                    tvBalance.setText("৳ " + user.optDouble("balance", 0.00));
                }
            }

            @Override
            public void onError(String error) {
                Toast.makeText(DashboardActivity.this, error, Toast.LENGTH_SHORT).show();
            }
        });
    }
}