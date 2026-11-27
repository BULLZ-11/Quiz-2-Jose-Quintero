package com.unichat.quizapijosequintero;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerPeliculas;
    private ArrayList<Pelicula> listaPeliculas;
    private PeliculaAdapter adapter;

    private final String API_KEY = "f29ca2064b1e6f4fca93d89c762c08a7";

    private final String URL_IMAGEN =
            "https://image.tmdb.org/t/p/w500";

    private final String URL_API =
            "https://api.themoviedb.org/3/movie/popular"
                    + "?api_key=" + API_KEY
                    + "&language=es-ES&page=1";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerPeliculas = findViewById(R.id.recyclerPeliculas);

        recyclerPeliculas.setLayoutManager(
                new LinearLayoutManager(this));

        listaPeliculas = new ArrayList<>();

        adapter = new PeliculaAdapter(listaPeliculas);

        recyclerPeliculas.setAdapter(adapter);

        obtenerPeliculas();
    }

    private void obtenerPeliculas() {

        RequestQueue queue = Volley.newRequestQueue(this);

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                URL_API,
                null,
                response -> {

                    try {

                        JSONArray resultados =
                                response.getJSONArray("results");

                        listaPeliculas.clear();

                        for (int i = 0; i < resultados.length(); i++) {

                            JSONObject objeto =
                                    resultados.getJSONObject(i);

                            String titulo =
                                    objeto.getString("title");

                            String fecha =
                                    objeto.optString("release_date");

                            double puntuacion =
                                    objeto.optDouble("vote_average", 0);

                            String imagen = objeto.isNull("poster_path")
                                    ? null
                                    : URL_IMAGEN + objeto.getString("poster_path");

                            Pelicula pelicula = new Pelicula(
                                    titulo,
                                    imagen,
                                    fecha,
                                    puntuacion
                            );

                            listaPeliculas.add(pelicula);
                        }

                        adapter.notifyDataSetChanged();

                    } catch (JSONException e) {

                        Toast.makeText(
                                this,
                                "Error al procesar los datos",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                },
                error -> {

                    Toast.makeText(
                            this,
                            "Error al conectar con la API",
                            Toast.LENGTH_LONG
                    ).show();
                }
        );

        queue.add(request);
    }
}
