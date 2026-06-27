package com.example.mybookcatalog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.List;

public class BannerAdapter extends RecyclerView.Adapter<BannerAdapter.BannerViewHolder> {

    private List<BannerItem> bannerItems;
    private OnBannerActionListener listener;

    public interface OnBannerActionListener {
        void onActionClick(BannerItem item);
    }

    public BannerAdapter(List<BannerItem> bannerItems, OnBannerActionListener listener) {
        this.bannerItems = bannerItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public BannerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_banner, parent, false);
        return new BannerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BannerViewHolder holder, int position) {
        BannerItem item = bannerItems.get(position);
        holder.title.setText(item.getTitle());
        holder.desc.setText(item.getDesc());
        holder.image.setImageResource(item.getImageResId());
        
        holder.btnAction.setOnClickListener(v -> {
            if (listener != null) {
                listener.onActionClick(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return bannerItems.size();
    }

    static class BannerViewHolder extends RecyclerView.ViewHolder {
        TextView title, desc;
        ImageView image;
        MaterialButton btnAction;

        public BannerViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.bannerTitle);
            desc = itemView.findViewById(R.id.bannerDesc);
            image = itemView.findViewById(R.id.bannerImage);
            btnAction = itemView.findViewById(R.id.btnBannerAction);
        }
    }

    public static class BannerItem {
        private String title;
        private String desc;
        private int imageResId;

        public BannerItem(String title, String desc, int imageResId) {
            this.title = title;
            this.desc = desc;
            this.imageResId = imageResId;
        }

        public String getTitle() { return title; }
        public String getDesc() { return desc; }
        public int getImageResId() { return imageResId; }
    }
}
