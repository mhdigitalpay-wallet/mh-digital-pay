package com.mhdigitalpay.wallet;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.mhdigitalpay.wallet.network.ApiClient;
import org.json.JSONObject;

public class RegisterActivity extends AppCompatActivity {
    private EditText etFullName, etPhone, etEmail, etPassword, etNid, etAddress;
    private Spinner spinnerAccountType;
    private Button btnSubmitRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etFullName = findViewById(R.id.etFullName);
        etPhone = findViewById(R.id.etPhone);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etNid = findViewById(R.id.etNid);
        etAddress = findViewById(R.id.etAddress);
        spinnerAccountType = findViewById(R.id.spinnerAccountType);
        btnSubmitRegister = findViewById(R.id.btnSubmitRegister);

        btnSubmitRegister.setOnClickListener(v -> performRegistration());
    }

    private void performRegistration() {
        String fullName = etFullName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String nid = etNid.getText().toString().trim();
        String address = etAddress.getText().toString().trim();
        String type = spinnerAccountType.getSelectedItem().toString().toLowerCase().contains("business") ? "business" : "personal";

        try {
            JSONObject body = new JSONObject();
            body.put("fullName", fullName);
            body.put("phone", phone);
            body.put("email", email);
            body.put("password", password);
            body.put("accountType", type);
            body.put("nidNumber", nid);
            body.put("address", address);
            body.put("division", "Dhaka");
            body.put("district", "Dhaka");
            body.put("upazila", "Savar");
            body.put("areaUnion", address);

            ApiClient.post("/auth/register", body, new ApiClient.ApiCallback() {
                @Override
                public void onSuccess(JSONObject response) {
                    Toast.makeText(RegisterActivity.this, "রেজিস্ট্রেশন সফল হয়েছে! অনুমোদন অপেক্ষা করুন।", Toast.LENGTH_LONG).show();
                    finish();
                }

                @Override
                public void onError(String error) {
                    Toast.makeText(RegisterActivity.this, error, Toast.LENGTH_LONG).show();
                }
            });
        } catch (Exception e) {
            Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show();
        }
    }
}