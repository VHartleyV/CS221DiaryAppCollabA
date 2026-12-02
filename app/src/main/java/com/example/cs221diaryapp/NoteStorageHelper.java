package com.example.cs221diaryapp;
import java.io.File;
import java.util.ArrayList;

import android.content.Context;
public class NoteStorageHelper {

    public void class Note{

        public String filename = "title.id";
        public String content = "content.id";
        public String img = "image.id";
        public String audio = "audio.id";

        public Note(String filename, String content, String img, String audio){
            this.filename = filename;
		    this.content = content;
            this.img = img;
            this.audio = audio;
        }
    }
    public class NoteList(){
        String folderName = "notes";
        ArrayList<File> NoteList = new ArrayList<File>();
		//get or create list directory
        private File getListDir(){
            File dir  = new File(context.getFilesDir(), folderName);
            if(!dir.exists()){
                dir.mkdir();
            }
			return dir;
        }
        private void loadList(){
			NoteList.clear();
			File dir = this.getListDir();
			File[] fileNoteList = dir.listFiles();
			for(int i = 0; i < fileNoteList.length(); i++){
				if (fileNoteList[i].getName().endsWith(".txt")){
				NoteList.add(fileNoteList[i]);
				}
			}
			}

        }

        public void addNote(Note){


		loadList();

        }
        public void deleteNote(){

			this.loadList();
        }

    }
}
