package com.mhdigitalpay.wallet;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.mhdigitalpay.wallet.network.ApiClient;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {
    private EditText etPhone, etPassword;
    private Button btnLogin, btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);

        btnLogin.setOnClickListener(v -> performLogin());
        btnRegister.setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));
    }

    private void performLogin() {
        String phone = etPhone.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (phone.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "দয়া করে মোবাইল নম্বর ও পাসওয়ার্ড দিন", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            JSONObject body = new JSONObject();
            body.put("identifier", phone);
            body.put("password", password);

            ApiClient.post("/auth/login", body, new ApiClient.ApiCallback() {
                @Override
                public void onSuccess(JSONObject response) {
                    String token = response.optString("pinToken", "");
                    ApiClient.setAuthToken(token);
                    Toast.makeText(MainActivity.this, "লগইন সফল হয়েছে!", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(MainActivity.this, DashboardActivity.class));
                    finish();
                }

                @Override
                public void onError(String error) {
                    Toast.makeText(MainActivity.this, error, Toast.LENGTH_LONG).show();
                }
            });
        } catch (Exception e) {
            Toast.makeText(this, "Request error", Toast.LENGTH_SHORT).show();
        }
    }
}