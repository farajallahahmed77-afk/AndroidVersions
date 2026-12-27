package com.example.androidversions;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AndroidVersionAdapter
        extends RecyclerView.Adapter<AndroidVersionAdapter.VersionViewHolder> {

    private final Context context;
    private final LayoutInflater inflater;
    private final ArrayList<AndroidVersion> versionList;
    private Toast toast;

    public AndroidVersionAdapter(Context context, ArrayList<AndroidVersion> versionList) {
        this.context = context;
        this.inflater = LayoutInflater.from(context);
        this.versionList = versionList;
    }

    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = inflater.inflate(R.layout.item_android_version, parent, false);
        return new VersionViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {
        AndroidVersion current = versionList.get(position);

        holder.logoImageView.setImageResource(current.imageResId);
        holder.logoImageView.setContentDescription(
                context.getString(R.string.logo_description, current.codeName));
        holder.codeNameView.setText(current.codeName);
        holder.versionView.setText(context.getString(R.string.version_label, current.version));

        int color = (position % 2 == 0) ? R.color.row_even : R.color.row_odd;
        holder.cardView.setCardBackgroundColor(ContextCompat.getColor(context, color));
    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }

    class VersionViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        private final CardView cardView;
        private final ImageView logoImageView;
        private final TextView codeNameView;
        private final TextView versionView;

        VersionViewHolder(View itemView) {
            super(itemView);
            cardView = (CardView) itemView;
            logoImageView = itemView.findViewById(R.id.logo_imageview);
            codeNameView = itemView.findViewById(R.id.code_name_textview);
            versionView = itemView.findViewById(R.id.version_textview);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            int mPosition = getLayoutPosition();
            AndroidVersion element = versionList.get(mPosition);
            if (toast != null) {
                toast.cancel();
            }
            toast = Toast.makeText(context, context.getString(
                    R.string.selected_message, element.codeName, element.version),
                    Toast.LENGTH_SHORT);
            toast.show();
        }
    }
}
