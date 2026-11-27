package com.example.guiaciudad;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
public class ListaFragment extends Fragment {
    public static ListaFragment nuevo(int posicion) {
        ListaFragment fragment = new ListaFragment();
        Bundle datos = new Bundle();
        datos.putInt("posicion", posicion);
        fragment.setArguments(datos);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View vista = inflater.inflate(R.layout.fragment_lista, container, false);
        ListView lista = vista.findViewById(R.id.listaLugares);

        int posicion = getArguments().getInt("posicion");

        final String[] lugares;
        if (posicion == 0) {
            lugares = new String[]{"Sagrada Família", "Park Güell"};
        }
        else if (posicion == 1) {
            lugares = new String[]{"Can Culleretes", "Els Quatre Gats"};
        }
        else {
            lugares = new String[]{"Parc de la Ciutadella", "Tibidabo"};
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_list_item_1,
                lugares);
        lista.setAdapter(adapter);

        lista.setOnItemClickListener((parent, view, i, id) ->
                Toast.makeText(requireContext(), lugares[i], Toast.LENGTH_SHORT).show());

        return vista;
    }
}