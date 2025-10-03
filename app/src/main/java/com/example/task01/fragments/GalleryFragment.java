package com.example.task01.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.task01.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

/**
 * GalleryFragment displays wedding photos and inspiration images
 * Allows couples to organize their wedding memories and inspiration
 */
public class GalleryFragment extends Fragment {

    private RecyclerView rvGallery;
    private FloatingActionButton fabAddPhoto;
    private TextView tvPhotoCount;
    private View layoutEmpty;

    private List<String> photoUrls;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_gallery, container, false);
        
        initViews(view);
        setupRecyclerView();
        setupClickListeners();
        loadSamplePhotos();
        
        return view;
    }

    private void initViews(View view) {
        rvGallery = view.findViewById(R.id.rv_gallery);
        fabAddPhoto = view.findViewById(R.id.fab_add_photo);
        tvPhotoCount = view.findViewById(R.id.tv_photo_count);
        layoutEmpty = view.findViewById(R.id.layout_empty);

        photoUrls = new ArrayList<>();
    }

    private void setupRecyclerView() {
        GridLayoutManager layoutManager = new GridLayoutManager(requireContext(), 2);
        rvGallery.setLayoutManager(layoutManager);
        // TODO: Create GalleryAdapter when implementing photo gallery feature
    }

    private void setupClickListeners() {
        fabAddPhoto.setOnClickListener(v -> showAddPhotoDialog());
    }

    private void loadSamplePhotos() {
        // TODO: Load sample photos or user's photos
        updateUI();
    }

    private void updateUI() {
        tvPhotoCount.setText(photoUrls.size() + " photos");
        
        boolean isEmpty = photoUrls.isEmpty();
        layoutEmpty.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        rvGallery.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
    }

    private void showAddPhotoDialog() {
        Toast.makeText(requireContext(), "Photo gallery feature coming soon!", Toast.LENGTH_SHORT).show();
    }
}
