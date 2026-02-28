package com.example.instagram;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.instagram.API.Environment_Variables;
import com.example.instagram.utils.SessionManager;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText usernameInput, passwordInput;
    private Button loginButton;
    private MaterialButton createAccountButton;
    private TextView forgotPasswordText;
    private ProgressBar progressBarLogin;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Check if user is already logged in
        sessionManager = new SessionManager(this);
        if (sessionManager.isLoggedIn()) {
            startActivity(new Intent(LoginActivity.this, MainActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_login);

        // Initialize UI elements
        usernameInput = findViewById(R.id.textInputEditText);
        passwordInput = findViewById(R.id.textInputEditText2);
        loginButton = findViewById(R.id.button);
        createAccountButton = findViewById(R.id.create_account_button);
        forgotPasswordText = findViewById(R.id.editTextText);
        progressBarLogin = findViewById(R.id.progressBarLogin);

        // Login Button Click Listener
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = usernameInput.getText().toString().trim();
                String password = passwordInput.getText().toString().trim();

                if (username.isEmpty() || password.isEmpty()) {
                    if (username.isEmpty())
                        usernameInput.setError("Enter username");
                    if (password.isEmpty())
                        passwordInput.setError("Enter password");
                } else {
                    loginUser(username, password);
                }
            }
        });

        // Create New Account Button Click Listener
        createAccountButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent);
            }
        });

        // Forgot Password Click Listener
        forgotPasswordText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, ForgotPasswordActivity.class);
                startActivity(intent);
            }
        });
    }

    private void loginUser(String username, String password) {
        // Show loading, disable button
        progressBarLogin.setVisibility(View.VISIBLE);
        loginButton.setEnabled(false);

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();
        params.put("username", username);
        params.put("password", password);

        client.post(Environment_Variables.USER_LOGIN_CONNECT_URL, params, new JsonHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                progressBarLogin.setVisibility(View.GONE);
                loginButton.setEnabled(true);

                try {
                    boolean success = response.getBoolean("success");

                    if (success) {
                        // Save session
                        String userId = response.optString("userId", "");
                        sessionManager.saveSession(username, userId);

                        Toast.makeText(LoginActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(LoginActivity.this, "Invalid Credentials", Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                    Toast.makeText(LoginActivity.this, "JSON Parsing Error: " + e.getMessage(), Toast.LENGTH_SHORT)
                            .show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                progressBarLogin.setVisibility(View.GONE);
                loginButton.setEnabled(true);

                if (errorResponse != null) {
                    Toast.makeText(LoginActivity.this, "Server Error: " + errorResponse.toString(), Toast.LENGTH_SHORT)
                            .show();
                } else {
                    Toast.makeText(LoginActivity.this, "Server not reachable. Check internet connection!",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
