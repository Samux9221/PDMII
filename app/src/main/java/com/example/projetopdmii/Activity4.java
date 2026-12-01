package com.example.projetopdmii;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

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

import java.util.ArrayList;
import java.util.Collections;

public class Activity4 extends AppCompatActivity {

    private ArrayList<Perguntas> listaPerguntas;
    private int indiceLista;
    private NavigationView navigation;
    private DrawerLayout drawer;

    private int qtdAcertos = 0;
    private int qtdErros = 0;
    private boolean foiVerificado = false;
    private boolean acertou = false;

    private TextView acertos, erros, numPergunta, textoPergunta;
    private RadioGroup radioGroup;
    private RadioButton alt1, alt2, alt3, alt4;
    private Button verificar, proximo;
    private ProgressBar progressBar;
    private ActionBarDrawerToggle action;
    private Toolbar toolbar;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_4);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.linearLayout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        toolbar = findViewById(R.id.toolbar3);

        //Atribuindo a toolbar o "poder" de ser uma actionBar | poder de ter botão de up, por exemplo - atribuo ações.
        setSupportActionBar(toolbar);

        drawer = findViewById(R.id.iddrawer);
        navigation = findViewById(R.id.idnavigation);

        action = new ActionBarDrawerToggle(this, drawer, toolbar, R.string.open, R.string.close);

        //tornando ele sensivel a eventos
        drawer.addDrawerListener(action);

        //sincronizando a action
        action.syncState();

        navigation.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                if(menuItem.getItemId() == R.id.idhome){
                    drawer.closeDrawers();
                    startActivity(new Intent(Activity4.this, TelaHome.class));
                    return true;
                };
                if(menuItem.getItemId() == R.id.idtela03){
                    drawer.closeDrawers();
                    startActivity(new Intent(Activity4.this, Activity3.class));
                    return true;
                };
                if(menuItem.getItemId() == R.id.idmusica){
                    drawer.closeDrawers();
                    startActivity(new Intent(Activity4.this, Tela02.class));
                    return true;
                };
                if(menuItem.getItemId() == R.id.idsobre){
                    drawer.closeDrawers();
                    startActivity(new Intent(Activity4.this, telaSobre.class));
                    return true;
                };
                if(menuItem.getItemId() == R.id.idquiz){
                    drawer.closeDrawers();
                    return false;
                };

                return false;
            }
        });

        // Mapeando os elementos
        acertos = findViewById(R.id.textView4);
        erros = findViewById(R.id.textView5);
        numPergunta = findViewById(R.id.textView6);
        textoPergunta = findViewById(R.id.textView7);

        alt1 = findViewById(R.id.radioButton);
        alt2 = findViewById(R.id.radioButton2);
        alt3 = findViewById(R.id.radioButton3);
        alt4 = findViewById(R.id.radioButton4);

        verificar = findViewById(R.id.button);
        proximo = findViewById(R.id.button4);
        progressBar = findViewById(R.id.progressBar);
        radioGroup = findViewById(R.id.radioGroup);
        listaPerguntas = new ArrayList<Perguntas>();

        carregaPerguntar();
        indiceLista = 0;

        subirPerguntas();
        atualizarPlacarEProgresso();
        configurarCliqueBotoes();
    }

    public void subirPerguntas() {
        Perguntas perguntaAtual = listaPerguntas.get(indiceLista);

        textoPergunta.setText(perguntaAtual.getPergunta());
        alt1.setText(perguntaAtual.getAlt1());
        alt2.setText(perguntaAtual.getAlt2());
        alt3.setText(perguntaAtual.getAlt3());
        alt4.setText(perguntaAtual.getAlt4());

        numPergunta.setText("Pergunta " + (indiceLista + 1) + " de " + listaPerguntas.size());

        resetarOpcoes();
        foiVerificado = false;
        verificar.setEnabled(true); //ativando o botão
    }

    private void configurarCliqueBotoes() {
        verificar.setOnClickListener(v -> {
            if (foiVerificado) return;

            RadioButton selecionado = null;
            if (alt1.isChecked()) selecionado = alt1;
            else if (alt2.isChecked()) selecionado = alt2;
            else if (alt3.isChecked()) selecionado = alt3;
            else if (alt4.isChecked()) selecionado = alt4;

            //caso não selecione nenhuma opção
            if (selecionado == null) {
                Toast.makeText(this, "Selecione uma opção antes de verificar!", Toast.LENGTH_SHORT).show();
                return;
            }

            String respostaCorreta = listaPerguntas.get(indiceLista).getGabarito();
            String respostaSelecionada = selecionado.getText().toString();

            if (respostaSelecionada.equals(respostaCorreta)) {
                selecionado.setTextColor(Color.GREEN);
                acertou = true;
            } else {
                selecionado.setTextColor(Color.RED);
                acertou = false;
                destacarRespostaCorreta(respostaCorreta);
            }

            foiVerificado = true;
            verificar.setEnabled(false); //desativando o botão
        });

        proximo.setOnClickListener(v -> {
            if (!foiVerificado) {
                Toast.makeText(this, "Clique em Verificar antes de ir para a próxima!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (acertou) {
                qtdAcertos++;
            } else {
                qtdErros++;
            }

            indiceLista++;

            //recomeçamos o loop de novo e atualizamos
            if (indiceLista < listaPerguntas.size()) {
                subirPerguntas();
                atualizarPlacarEProgresso();
            } else {
                //se não, encerramos aqui mesmo
                atualizarPlacarEProgresso();
                Toast.makeText(this, "Quiz Concluído! Acertos: " + qtdAcertos + " | Erros: " + qtdErros, Toast.LENGTH_LONG).show();
                proximo.setEnabled(false);
            }
        });
    }

    private void resetarOpcoes() {
        if (radioGroup != null) {
            radioGroup.clearCheck();
        } else {
            alt1.setChecked(false);
            alt2.setChecked(false);
            alt3.setChecked(false);
            alt4.setChecked(false);
        }

        alt1.setTextColor(Color.BLACK);
        alt2.setTextColor(Color.BLACK);
        alt3.setTextColor(Color.BLACK);
        alt4.setTextColor(Color.BLACK);
    }

    private void destacarRespostaCorreta(String respostaCorreta) {
        if (alt1.getText().toString().equals(respostaCorreta)) alt1.setTextColor(Color.GREEN);
        if (alt2.getText().toString().equals(respostaCorreta)) alt2.setTextColor(Color.GREEN);
        if (alt3.getText().toString().equals(respostaCorreta)) alt3.setTextColor(Color.GREEN);
        if (alt4.getText().toString().equals(respostaCorreta)) alt4.setTextColor(Color.GREEN);
    }

    private void atualizarPlacarEProgresso() {
        acertos.setText("Acertos: " + qtdAcertos);
        erros.setText("Erros: " + qtdErros);

        if (progressBar != null && !listaPerguntas.isEmpty()) {
            int progresso = (indiceLista * 100) / listaPerguntas.size();
            progressBar.setProgress(progresso);
        }
    }

    public void carregaPerguntar() {
        listaPerguntas.add(new Perguntas(
                "Qual linguagem é utilizada para desenvolver aplicativos Android?",
                "Python", "Java", "HTML", "PHP", "Java"
        ));

        listaPerguntas.add(new Perguntas(
                "Qual é a função do arquivo AndroidManifest.xml?",
                "Armazenar imagens", "Definir informações do aplicativo", "Criar botões", "Executar cálculos", "Definir informações do aplicativo"
        ));

        listaPerguntas.add(new Perguntas(
                "Para que serve o método onCreate()?",
                "Excluir o aplicativo", "Inicializar a Activity", "Fechar o Android Studio", "Criar uma imagem", "Inicializar a Activity"
        ));

        listaPerguntas.add(new Perguntas(
                "Qual componente é utilizado para exibir textos na tela?",
                "Button", "EditText", "TextView", "ImageView", "TextView"
        ));

        listaPerguntas.add(new Perguntas(
                "Qual componente permite que o usuário digite informações?",
                "TextView", "EditText", "ImageView", "LinearLayout", "EditText"
        ));

        listaPerguntas.add(new Perguntas(
                "Qual componente representa um botão?",
                "Button", "TextView", "ImageView", "ScrollView", "Button"
        ));

        listaPerguntas.add(new Perguntas(
                "Qual método é utilizado para identificar um componente pelo ID?",
                "setText()", "findViewById()", "onCreate()", "getString()", "findViewById()"
        ));

        listaPerguntas.add(new Perguntas(
                "Para que serve o método setText()?",
                "Alterar a cor da tela", "Definir um texto", "Fechar o aplicativo", "Criar uma Activity", "Definir um texto"
        ));

        listaPerguntas.add(new Perguntas(
                "Qual método permite executar uma ação ao clicar em um botão?",
                "setOnClickListener()", "setText()", "findViewById()", "onCreate()", "setOnClickListener()"
        ));

        listaPerguntas.add(new Perguntas(
                "Qual é a função do arquivo XML no Android Studio?",
                "Armazenar músicas", "Definir a interface visual", "Executar o aplicativo", "Criar bancos de dados", "Definir a interface visual"
        ));

        listaPerguntas.add(new Perguntas(
                "Para que serve o comando setContentView()?",
                "Definir o layout da tela", "Criar uma senha", "Apagar um arquivo", "Alterar o idioma", "Definir o layout da tela"
        ));

        listaPerguntas.add(new Perguntas(
                "Qual componente é utilizado para exibir imagens?",
                "Button", "EditText", "ImageView", "TextView", "ImageView"
        ));

        listaPerguntas.add(new Perguntas(
                "Para que serve o LinearLayout?",
                "Organizar componentes em uma direção", "Reproduzir vídeos", "Criar senhas", "Fechar telas", "Organizar componentes em uma direção"
        ));

        listaPerguntas.add(new Perguntas(
                "Qual comando é utilizado para abrir outra Activity?",
                "Toast", "Intent", "TextView", "Button", "Intent"
        ));

        listaPerguntas.add(new Perguntas(
                "Para que serve o Toast?",
                "Exibir uma mensagem rápida", "Criar uma tela", "Adicionar uma imagem", "Apagar informações", "Exibir uma mensagem rápida"
        ));

        listaPerguntas.add(new Perguntas(
                "Qual é a função do ScrollView?",
                "Adicionar música", "Permitir rolagem do conteúdo", "Criar botões", "Alterar fontes", "Permitir rolagem do conteúdo"
        ));

        listaPerguntas.add(new Perguntas(
                "O que significa o atributo android:id?",
                "Identificar um componente", "Alterar o tamanho da tela", "Definir uma cor", "Criar uma animação", "Identificar um componente"
        ));

        listaPerguntas.add(new Perguntas(
                "Qual atributo define o texto exibido em um TextView no XML?",
                "android:layout_width", "android:text", "android:id", "android:background", "android:text"
        ));

        listaPerguntas.add(new Perguntas(
                "Para que serve o atributo android:layout_width?",
                "Definir a largura do componente", "Definir a cor do texto", "Adicionar uma imagem", "Criar um botão", "Definir a largura do componente"
        ));

        listaPerguntas.add(new Perguntas(
                "Qual valor faz um componente ocupar todo o espaço disponível no layout?",
                "wrap_content", "match_parent", "fill_text", "auto_size", "match_parent"
        ));

        Collections.shuffle(listaPerguntas); //embaralhando a ordem da lista
    }
}