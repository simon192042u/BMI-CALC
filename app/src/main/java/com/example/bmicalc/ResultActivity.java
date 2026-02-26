@Override
protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_result);

    // Aktiviert den Zurück-Pfeil oben links
    if (getSupportActionBar() != null) {
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
    }

    // ... dein restlicher Code zum Anzeigen des BMI ...
}

// Die Aktion für den Zurück-Pfeil
@Override
public boolean onSupportNavigateUp() {
    finish();
    return true;
}