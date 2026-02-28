package com.example.instagram;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.instagram.API.Environment_Variables;
import com.example.instagram.utils.ValidationUtils;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class ForgotPasswordActivity extends AppCompatActivity {

    private EditText editTextEmail;
    private Button btnResetPassword, btnBackToLogin;
    private ProgressBar progressBarForgot;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        // Initialize UI elements
        editTextEmail = findViewById(R.id.editTextEmail);
        btnResetPassword = findViewById(R.id.btnResetPassword);
        btnBackToLogin = findViewById(R.id.btnBackToLogin);
        progressBarForgot = findViewById(R.id.progressBarForgot);

        // Reset Password Button Click Listener
        btnResetPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = editTextEmail.getText().toString().trim();

                editTextEmail.setError(null);

                if (email.isEmpty()) {
                    editTextEmail.setError("Please enter your email");
                    return;
                }

                if (!ValidationUtils.isValidEmail(email)) {
                    editTextEmail.setError("Enter a valid email address");
                    return;
                }

                resetPassword(email);
            }
        });

        // Back to Login
        btnBackToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToLogin();
            }
        });
    }

    private void resetPassword(String email) {
        progressBarForgot.setVisibility(View.VISIBLE);
        btnResetPassword.setEnabled(false);

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();
        params.put("email", email);

        client.post(Environment_Variables.FORGOT_PASSWORD_CONNECT_URL, params, new JsonHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                progressBarForgot.setVisibility(View.GONE);
                btnResetPassword.setEnabled(true);

                try {
                    boolean success = response.getBoolean("success");
                    if (success) {
                        Toast.makeText(ForgotPasswordActivity.this,
                                "Check your email for a reset link", Toast.LENGTH_LONG).show();
                        btnResetPassword.setEnabled(false); // Disable after success
                    } else {
                        String message = response.optString("message", "Failed to send reset link");
                        Toast.makeText(ForgotPasswordActivity.this, message, Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                    Toast.makeText(ForgotPasswordActivity.this,
                            "JSON Parsing Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                progressBarForgot.setVisibility(View.GONE);
                btnResetPassword.setEnabled(true);

                if (errorResponse != null) {
                    Toast.makeText(ForgotPasswordActivity.this,
                            "Server Error: " + errorResponse.toString(), Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(ForgotPasswordActivity.this,
                            "Server not reachable. Check internet connection!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void navigateToLogin() {
        Intent intent = new Intent(ForgotPasswordActivity.this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }

    @SuppressWarnings("deprecation")
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        navigateToLogin();
    }
}
