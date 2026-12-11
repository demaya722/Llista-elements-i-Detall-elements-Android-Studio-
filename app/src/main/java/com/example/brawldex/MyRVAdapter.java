
package com.example.brawldex;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

public class MyRVAdapter extends RecyclerView.Adapter<MyRVAdapter.MyViewHolder> {

    Brawler[] dades;
    private LayoutInflater mInflater;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    public Brawler getItem(int position) {
        return dades[position];
    }

    // Constructor
    public MyRVAdapter(Context context, Brawler[] dades, OnItemClickListener listener) {
        super();
        this.mInflater = LayoutInflater.from(context);
        this.dades = dades;
        this.listener = listener;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.item_brawler, parent, false);
        return new MyViewHolder(view);
    }

    // Mostrar les dades dels Brawlers
    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {

        Brawler brawler = dades[position];

        holder.tvNumero.setText("Núm. " + brawler.getId());
        holder.tvNom.setText(brawler.getNom());
        holder.tvRaresa.setText("Raresa: " + brawler.getRaresa());
        holder.tvClasse.setText("Classe: " + brawler.getClasse());
        holder.tvVida.setText("Vida: " + brawler.getVida());

        // Imatge del Brawler
        Context context = holder.itemView.getContext();

        int imatge = context.getResources().getIdentifier(
                brawler.getImatge(),
                "drawable",
                context.getPackageName()
        );

        holder.imgBrawler.setImageResource(imatge);

        // Color segons la raresa
        switch (brawler.getRaresa()) {

            case "Inicial":
                holder.itemView.setBackgroundColor(Color.parseColor("#526987"));
                break;

            case "Especial":
                holder.itemView.setBackgroundColor(Color.parseColor("#387D35"));
                break;

            case "Superespecial":
                holder.itemView.setBackgroundColor(Color.parseColor("#2864BC"));
                break;

            case "Èpic":
                holder.itemView.setBackgroundColor(Color.parseColor("#813FC0"));
                break;

            case "Mític":
                holder.itemView.setBackgroundColor(Color.parseColor("#AD343F"));
                break;

            case "Llegendari":
                holder.itemView.setBackgroundColor(Color.parseColor("#9B7919"));
                break;

            default:
                holder.itemView.setBackgroundColor(Color.GRAY);
                break;
        }

        // Color del nom segons la classe
        switch (brawler.getClasse()) {

            case "Destructor":
                holder.tvNom.setTextColor(Color.WHITE);
                break;

            case "Tanc":
                holder.tvNom.setTextColor(Color.parseColor("#75B9FF"));
                break;

            case "Assassí":
                holder.tvNom.setTextColor(Color.parseColor("#FF9696"));
                break;

            case "Suport":
                holder.tvNom.setTextColor(Color.parseColor("#93E5A0"));
                break;

            case "Control":
                holder.tvNom.setTextColor(Color.parseColor("#D8B4FE"));
                break;

            case "Artilleria":
                holder.tvNom.setTextColor(Color.parseColor("#FFB875"));
                break;

            case "Tirador":
                holder.tvNom.setTextColor(Color.parseColor("#FFE475"));
                break;

            default:
                holder.tvNom.setTextColor(Color.WHITE);
                break;
        }

        // Estrella de favorit
        if (brawler.isFavorit()) {
            holder.imgFavorit.setImageResource(android.R.drawable.btn_star_big_on);
        } else {
            holder.imgFavorit.setImageResource(android.R.drawable.btn_star_big_off);
        }
    }

    // Número total de Brawlers
    @Override
    public int getItemCount() {
        return dades.length;
    }

    // ViewHolder
    public class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvNumero, tvNom, tvRaresa, tvClasse, tvVida;
        ImageView imgBrawler, imgFavorit;

        MyViewHolder(View itemView) {

            super(itemView);

            tvNumero = itemView.findViewById(R.id.tvNumero);
            tvNom = itemView.findViewById(R.id.tvNom);
            tvRaresa = itemView.findViewById(R.id.tvRaresa);
            tvClasse = itemView.findViewById(R.id.tvClasse);
            tvVida = itemView.findViewById(R.id.tvVida);

            imgBrawler = itemView.findViewById(R.id.imgBrawler);
            imgFavorit = itemView.findViewById(R.id.imgFavorit);

            // Listener del RecyclerView
            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        listener.onItemClick(position);
                    }
                }
            });
        }
    }
}
