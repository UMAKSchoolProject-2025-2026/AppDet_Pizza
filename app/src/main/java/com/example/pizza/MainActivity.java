package com.example.pizza;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button button, button2;
    TextView txtreciept;
    RadioButton rdoHam, rdoHaw, rdoSizeThin, rdoSizeMed, rdoSizeLarge, rdoCrustThin, rdoCrustThick;
    CheckBox chkExtraCheese, chkMushroom, chkOnion, chkTomatoes, chkPine;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);


        button = findViewById(R.id.button);
        button2 = findViewById(R.id.button2);
        txtreciept = findViewById(R.id.txtreciept);
        rdoHam = findViewById(R.id.rdoHam);
        rdoHaw = findViewById(R.id.rdoHaw);
        rdoSizeThin = findViewById(R.id.rdoSizeThin);
        rdoSizeMed = findViewById(R.id.rdoSizeMed);
        rdoSizeLarge = findViewById(R.id.rdoSizeLarge);
        rdoCrustThin = findViewById(R.id.rdoCrustThin);
        rdoCrustThick = findViewById(R.id.rdoCrustThick);

        chkExtraCheese = findViewById(R.id.chkExtraCheese);
        chkMushroom = findViewById(R.id.chkMushroom);
        chkOnion = findViewById(R.id.chkOnion);
        chkTomatoes = findViewById(R.id.chkTomatoes);
        chkPine = findViewById(R.id.chkPine);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                processOrder();
            }
        });

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                newOrder();
            }
        });
    }

    private void processOrder() {
        double basePrice = 0;
        String pizzaType = "";
        String size = "";
        String crust = "";
        StringBuilder toppings = new StringBuilder();

        // Pizza Type and Size logic
        if (rdoHaw.isChecked()) {
            pizzaType = "Hawaiian";
            if (rdoSizeThin.isChecked()) {
                basePrice = 100;
                size = "Small";
            } else if (rdoSizeMed.isChecked()) {
                basePrice = 150;
                size = "Medium";
            } else if (rdoSizeLarge.isChecked()) {
                basePrice = 200;
                size = "Large";
            }
        } else if (rdoHam.isChecked()) {
            pizzaType = "Ham & Cheese";
            if (rdoSizeThin.isChecked()) {
                basePrice = 200;
                size = "Small";
            } else if (rdoSizeMed.isChecked()) {
                basePrice = 300;
                size = "Medium";
            } else if (rdoSizeLarge.isChecked()) {
                basePrice = 400;
                size = "Large";
            }
        }

        if (pizzaType.isEmpty() || size.isEmpty()) {
            Toast.makeText(this, "Please select pizza type and size", Toast.LENGTH_SHORT).show();
            return;
        }

        // Crust logic
        if (rdoCrustThick.isChecked()) {
            basePrice *= 1.5;
            crust = "Thick";
        } else if (rdoCrustThin.isChecked()) {
            crust = "Thin";
        } else {
            Toast.makeText(this, "Please select crust type", Toast.LENGTH_SHORT).show();
            return;
        }

        double toppingPrice = 0;
        if (chkTomatoes.isChecked()) {
            toppingPrice += 10;
            toppings.append("\n 🍅 Tomatoes - 10");
        }
        if (chkOnion.isChecked()) {
            toppingPrice += 10;
            toppings.append("\n🧅 Onions - 10");
        }
        if (chkPine.isChecked()) {
            toppingPrice += 15;
            toppings.append("\n🍍 Pineapple - 15");
        }
        if (chkExtraCheese.isChecked()) {
            toppingPrice += 20;
            toppings.append("\n🧀 Extra Cheese - 20");
        }
        if (chkMushroom.isChecked()) {
            toppingPrice += 20;
            toppings.append("\n Mushrooms - 20");
        }

        double total = basePrice + toppingPrice;

        String receipt = "Pizza: " + pizzaType +
                "\nSize: " + size +
                "\nCrust: " + crust +
                "\nBase Price: " + basePrice +
                "\n\nToppings: " + (toppings.length() == 0 ? "None" : toppings.toString()) +
                "\n--------------------" +
                "\nTOTAL: " + total;

        txtreciept.setText(receipt);
        txtreciept.setVisibility(View.VISIBLE);
    }

    private void newOrder() {
        rdoHaw.setChecked(false);
        rdoHam.setChecked(false);
        rdoSizeThin.setChecked(false);
        rdoSizeMed.setChecked(false);
        rdoSizeLarge.setChecked(false);
        rdoCrustThin.setChecked(false);
        rdoCrustThick.setChecked(false);
        chkExtraCheese.setChecked(false);
        chkMushroom.setChecked(false);
        chkOnion.setChecked(false);
        chkTomatoes.setChecked(false);
        chkPine.setChecked(false);
        txtreciept.setText("");
        txtreciept.setVisibility(View.INVISIBLE);
    }
}
