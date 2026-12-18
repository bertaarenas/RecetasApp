package com.example.recetasapp;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
public class FormularioReceta {

    private RecetaRepository repository;
    private EditText etNombre, etIngredientes, etTiempo;
    private Spinner spDificultad;
    private CheckBox cbFavorita;
    private long recetaId = -1;

    private final String[] dificultad = {"Fácil", "Intermedio", "Difícil"};

    


}
