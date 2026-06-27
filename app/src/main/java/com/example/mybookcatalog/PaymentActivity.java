package com.example.mybookcatalog;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class PaymentActivity extends AppCompatActivity {

    private TextInputEditText etFullName, etPhone, etAddress, etEmail;
    private TextInputEditText etMpesaNumber, etCardNumber, etCardHolder, etCardExpiry, etCardCVV;
    private LinearLayout layoutMpesaFields, layoutCardFields;
    private RadioGroup rgPaymentMethods;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        // Delivery fields
        etFullName = findViewById(R.id.etFullName);
        etPhone = findViewById(R.id.etPhone);
        etAddress = findViewById(R.id.etAddress);
        etEmail = findViewById(R.id.etEmail);

        // Payment fields
        etMpesaNumber = findViewById(R.id.etMpesaNumber);
        etCardNumber = findViewById(R.id.etCardNumber);
        etCardHolder = findViewById(R.id.etCardHolder);
        etCardExpiry = findViewById(R.id.etCardExpiry);
        etCardCVV = findViewById(R.id.etCardCVV);

        layoutMpesaFields = findViewById(R.id.layoutMpesaFields);
        layoutCardFields = findViewById(R.id.layoutCardFields);
        rgPaymentMethods = findViewById(R.id.rgPaymentMethods);

        rgPaymentMethods.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbMpesa) {
                layoutMpesaFields.setVisibility(View.VISIBLE);
                layoutCardFields.setVisibility(View.GONE);
            } else if (checkedId == R.id.rbCard) {
                layoutMpesaFields.setVisibility(View.GONE);
                layoutCardFields.setVisibility(View.VISIBLE);
            } else {
                layoutMpesaFields.setVisibility(View.GONE);
                layoutCardFields.setVisibility(View.GONE);
            }
        });

        TextView tvTotal = findViewById(R.id.tvPaymentTotal);
        int total = CartManager.getInstance().getSubtotal();
        tvTotal.setText("KSh " + total);

        MaterialButton btnPayNow = findViewById(R.id.btnPayNow);
        btnPayNow.setOnClickListener(v -> validateAndConfirm());
    }

    private void validateAndConfirm() {
        // Required delivery fields
        if (TextUtils.isEmpty(etFullName.getText())) {
            etFullName.setError("Required");
            etFullName.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(etPhone.getText())) {
            etPhone.setError("Required");
            etPhone.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(etAddress.getText())) {
            etAddress.setError("Required");
            etAddress.requestFocus();
            return;
        }

        int selectedId = rgPaymentMethods.getCheckedRadioButtonId();
        if (selectedId == -1) {
            Toast.makeText(this, "Please select a payment method", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedId == R.id.rbMpesa) {
            if (TextUtils.isEmpty(etMpesaNumber.getText())) {
                etMpesaNumber.setError("Required");
                etMpesaNumber.requestFocus();
                return;
            }
            simulateMpesaPrompt();
        } else if (selectedId == R.id.rbCard) {
            if (TextUtils.isEmpty(etCardNumber.getText())) {
                etCardNumber.setError("Required");
                etCardNumber.requestFocus();
                return;
            }
            if (TextUtils.isEmpty(etCardHolder.getText())) {
                etCardHolder.setError("Required");
                etCardHolder.requestFocus();
                return;
            }
            if (TextUtils.isEmpty(etCardExpiry.getText())) {
                etCardExpiry.setError("Required");
                etCardExpiry.requestFocus();
                return;
            }
            if (TextUtils.isEmpty(etCardCVV.getText())) {
                etCardCVV.setError("Required");
                etCardCVV.requestFocus();
                return;
            }
            completePayment();
        } else {
            // Cash on delivery
            completePayment();
        }
    }

    private void simulateMpesaPrompt() {
        Toast.makeText(this, "Sending M-Pesa prompt to " + etMpesaNumber.getText() + "...", Toast.LENGTH_LONG).show();
        // Simulate a small delay for the prompt
        rgPaymentMethods.postDelayed(this::completePayment, 2500);
    }

    private void completePayment() {
        Toast.makeText(this, "Order placed successfully!", Toast.LENGTH_LONG).show();
        CartManager.getInstance().clearCart();
        Intent intent = new Intent(PaymentActivity.this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }
}
