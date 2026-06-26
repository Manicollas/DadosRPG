package br.com.curso.dadosrpg;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    // 1. Declaramos as variáveis que representarão nossos componentes visuais
    private TextView txtResultado;
    private Button btnRolar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Faz a ligação com o XML

        // 2. Fazemos a ponte: O Java localiza os componentes na tela usando os IDs
        txtResultado = findViewById(R.id.txt_resultado);
        btnRolar = findViewById(R.id.btn_rolar);

        // 3. Programamos a ação ao clicar no botão
        btnRolar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rolarDado(); // Chama a nossa função de sorteio
            }
        });
    }

    /**
     * Sorteia um número de 1 a 20 e atualiza a tela
     */
    private void rolarDado() {
        // 4. Cria um gerador de números aleatórios
        Random gerador = new Random();

        // 5. Sorteia um número de 0 a 19 e soma 1 (resultado final: 1 a 20)
        int numero = gerador.nextInt(20) + 1;

        // 6. Atualiza o texto na tela
        // Importante: setText sempre precisa de Texto (String), por isso o String.valueOf
        txtResultado.setText(String.valueOf(numero));
    }
}
