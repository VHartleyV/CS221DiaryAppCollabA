package com.example.cs221diaryapp;
import android.content.Intent;
import android.net.Uri;

import java.util.UUID;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.io.BufferedReader;
import org.json.JSONObject;
import org.json.JSONException;
import java.util.ArrayList;

import android.content.Context;
	    
public class NoteStorageHelper {
		public static class Note{
	
		public final String id;
		public String title;
	    public String content;
		public String img = "";
	    public String audio = "";
	
	    public Note(String title, String content, String img, String audio){
			this.id = UUID.randomUUID().toString();
	        this.title = title;
		    this.content = content;
	        this.img = img;
	        this.audio = audio;
	        }
	    public Note(String id, String title, String content, String img, String audio){
			this.id = id; 
	        this.title = title;
		    this.content = content;
	        this.img = img;
	        this.audio = audio;
	        }
	
	    }

		String folderName = "notes";
		private final Context context;
        ArrayList<Note> notelist = new ArrayList<Note>();
		//constructor
		public NoteStorageHelper(Context context){
		this.context = context.getApplicationContext();
		}
		//get or create list directory
        private File getListDir(){
            File dir  = new File(context.getFilesDir(), folderName);
            if(!dir.exists()){
                dir.mkdir();
            }
			return dir;
        }
        public void loadList(){
			notelist.clear();
			File dir = this.getListDir();
			File[] fileNoteList = dir.listFiles();
			if (fileNoteList == null) {
				return;
				}
			for(int i = 0; i < fileNoteList.length; i++){
				if (fileNoteList[i].getName().endsWith(".json")){
				try(BufferedReader reader = new BufferedReader(
				new InputStreamReader(new FileInputStream(
				fileNoteList[i]), StandardCharsets.UTF_8))){
				String line;
				StringBuilder sb = new StringBuilder();
				while ((line = reader.readLine()) != null){
					sb.append(line);
					}
				String name = fileNoteList[i].getName();
				String id = name.substring(0, name.length() - ".json".length());
				JSONObject json = new JSONObject(sb.toString());
				Note newNote = new Note(id, json.optString("title"), json.optString("content"), json.optString("img"), json.optString("audio"));
				notelist.add(newNote);

				}
				catch (IOException | JSONException e){
				e.printStackTrace();	
				}
			}
		}
        }

		private File fileFor(Note note){
		return new File(getListDir(), note.id + ".json");
		}
		public void saveList(){
		for (Note note : notelist){
				File newFile = fileFor(note);
				try(BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(newFile), StandardCharsets.UTF_8) )){
					JSONObject json = new JSONObject();
					json.put("title", note.title);
					json.put("content", note.content);
					json.put("img", note.img);
					json.put("audio", note.audio);
					writer.write(json.toString());	
					}
				catch(IOException | JSONException e){
					e.printStackTrace();
					}
				}
		}
        public void addNote(Note note){
			notelist.add(note); 
			saveList();
        }
        public void deleteNote(Note note){
			File fileToDelete = fileFor(note);
			fileToDelete.delete();
			notelist.remove(note);
		    releaseUri(note.img);
			releaseUri(note.audio);
			}
		private void releaseUri(String uriString) {
			if (uriString.isEmpty()) return;
			try {
				context.getContentResolver().releasePersistableUriPermission(
						Uri.parse(uriString), Intent.FLAG_GRANT_READ_URI_PERMISSION);
			} catch (SecurityException ignored) {}
		}
			}



