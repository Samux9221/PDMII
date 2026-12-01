package com.example.projetopdmii;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;


public class telaSobre extends AppCompatActivity {

    private TextView text, titulo;
    private DrawerLayout drawer;
    private NavigationView navigation;
    private ActionBarDrawerToggle action;
    private Toolbar toolbar;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_sobre);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.idlinearsobre), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        text = findViewById(R.id.textView9);
        titulo = findViewById(R.id.textView8);

        text.setText("Sou estudante do curso técnico do Instituto Federal do Sul de Minas Gerais (IFSULDEMINAS), Campus Poços de Caldas. Atualmente, estou desenvolvendo um projeto como parte da minha formação acadêmica, buscando colocar em prática os conhecimentos adquiridos ao longo do curso. Tenho interesse em aprender coisas novas, desenvolver minhas habilidades e adquirir experiências que contribuam para meu crescimento pessoal e profissional.");
        titulo.setText("Sobre mim");

        toolbar = findViewById(R.id.toolbar4);

        //Atribuindo a toolbar o "poder" de ser uma actionBar | poder de ter botão de up, por exemplo - atribuo ações.
        setSupportActionBar(toolbar);

        drawer = findViewById(R.id.drawerLayout);
        navigation = findViewById(R.id.idnavigation);

        action = new ActionBarDrawerToggle(this, drawer, toolbar, R.string.open, R.string.close);

        //tornando ele sensivel a eventos
        drawer.addDrawerListener(action);

        //sincronizando a action
        action.syncState();

        navigation.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                if (menuItem.getItemId() == R.id.idhome) {
                    drawer.closeDrawers();
                    startActivity(new Intent(telaSobre.this, TelaHome.class));
                    return true;
                };
                if (menuItem.getItemId() == R.id.idtela03) {
                    drawer.closeDrawers();
                    startActivity(new Intent(telaSobre.this, Activity3.class));
                    return true;
                };
                if (menuItem.getItemId() == R.id.idmusica) {
                    drawer.closeDrawers();
                    startActivity(new Intent(telaSobre.this, Tela02.class));
                    return true;
                };
                if (menuItem.getItemId() == R.id.idsobre) {
                    drawer.closeDrawers();
                    return false;
                };
                if (menuItem.getItemId() == R.id.idquiz) {
                    drawer.closeDrawers();
                    startActivity(new Intent(telaSobre.this, Activity4.class));
                    return true;
                };

                return false;
            }
        });
    }
}
