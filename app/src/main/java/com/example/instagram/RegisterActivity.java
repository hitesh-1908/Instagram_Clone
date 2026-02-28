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

public class RegisterActivity extends AppCompatActivity {

    private EditText editTextUsername, editTextEmail, editTextPassword;
    private Button btnRegister, btnGoToLogin;
    private ProgressBar progressBarRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Initialize UI elements
        editTextUsername = findViewById(R.id.editTextUsername);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        btnRegister = findViewById(R.id.btnRegister);
        btnGoToLogin = findViewById(R.id.btnGoToLogin);
        progressBarRegister = findViewById(R.id.progressBarRegister);

        // Register Button Click Listener
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = editTextUsername.getText().toString().trim();
                String email = editTextEmail.getText().toString().trim();
                String password = editTextPassword.getText().toString().trim();

                // Clear previous errors
                editTextUsername.setError(null);
                editTextEmail.setError(null);
                editTextPassword.setError(null);

                // Validate inputs
                if (!ValidationUtils.isNotEmpty(username, email, password)) {
                    if (username.isEmpty())
                        editTextUsername.setError("Username is required");
                    if (email.isEmpty())
                        editTextEmail.setError("Email is required");
                    if (password.isEmpty())
                        editTextPassword.setError("Password is required");
                    return;
                }

                if (!ValidationUtils.isValidUsername(username)) {
                    editTextUsername.setError("Min 3 chars, only letters, numbers & underscore");
                    return;
                }

                if (!ValidationUtils.isValidEmail(email)) {
                    editTextEmail.setError("Enter a valid email address");
                    return;
                }

                if (!ValidationUtils.isValidPassword(password)) {
                    editTextPassword.setError("Min 6 chars with at least 1 number");
                    return;
                }

                registerUser(username, email, password);
            }
        });

        // Go to Login Screen
        btnGoToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToLogin();
            }
        });
    }

    private void registerUser(String username, String email, String password) {
        // Show loading, disable button
        progressBarRegister.setVisibility(View.VISIBLE);
        btnRegister.setEnabled(false);

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();
        params.put("username", username);
        params.put("email", email);
        params.put("password", password);

        client.post(Environment_Variables.USER_REGISTER_CONNECT_URL, params, new JsonHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                progressBarRegister.setVisibility(View.GONE);
                btnRegister.setEnabled(true);

                try {
                    boolean success = response.getBoolean("success");
                    if (success) {
                        Toast.makeText(RegisterActivity.this, "Account created successfully!", Toast.LENGTH_SHORT)
                                .show();
                        navigateToLogin();
                    } else {
                        String message = response.optString("message", "Registration failed");
                        Toast.makeText(RegisterActivity.this, message, Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                    Toast.makeText(RegisterActivity.this, "JSON Parsing Error: " + e.getMessage(), Toast.LENGTH_SHORT)
                            .show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                progressBarRegister.setVisibility(View.GONE);
                btnRegister.setEnabled(true);

                if (errorResponse != null) {
                    Toast.makeText(RegisterActivity.this, "Server Error: " + errorResponse.toString(),
                            Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(RegisterActivity.this, "Server not reachable. Check internet connection!",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void navigateToLogin() {
        Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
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
