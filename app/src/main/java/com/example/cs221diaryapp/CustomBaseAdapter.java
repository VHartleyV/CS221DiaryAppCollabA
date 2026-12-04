package com.example.cs221diaryapp;

import android.net.Uri;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class CustomBaseAdapter extends BaseAdapter {

    Context context;
    LayoutInflater inflater;
    ArrayList<NoteStorageHelper.Note> notes;
    public CustomBaseAdapter(Context context, ArrayList<NoteStorageHelper.Note> notes) {
        this.context = context;
        this.notes = notes;
        inflater = LayoutInflater.from(context);
    }
    @Override
    public int getCount() {
        return notes.size();
    }

    @Override
    public Object getItem(int i) {
        return notes.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        convertView = inflater.inflate(R.layout.activity_custom_list_view, null);
        TextView txtView = (TextView) convertView.findViewById(R.id.textView);
        ImageView itemImg = (ImageView) convertView.findViewById(R.id.ImageIcon);

        NoteStorageHelper.Note note = notes.get(position);
        txtView.setText(note.title);
     
		if (note.img != null || !note.img.isEmpty()){
			itemImg.setImageURI(Uri.parse(note.img));
		}else{
			itemImg.setImageResource(android.R.drawable.ic_menu_gallery);
		}
        return convertView;
    }
}
