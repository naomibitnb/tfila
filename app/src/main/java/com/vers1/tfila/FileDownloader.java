package com.vers1.tfila;

import android.content.Context;
import android.os.Environment;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.FirebaseException;
import com.google.firebase.storage.FileDownloadTask;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.ListResult;
import com.google.firebase.storage.StorageException;
import com.google.firebase.storage.StorageReference;
import com.vers1.tfila.Enums.Noosach;

import java.io.File;

public class FileDownloader {
    private static FileDownloader  fileDownloader;

//    String ashkenaz_sfard_hazan = "Ittai";
//    String em_moroco_hazan = "Ziv";


    FirebaseStorage storage = FirebaseStorage.getInstance();
    StorageReference storageRef = storage.getReference();
    StorageReference ittaiRef = storageRef.child(getHazan(Noosach.ASHKENAZ));
    StorageReference zivRef = storageRef.child(getHazan(Noosach.EM));

    private FileDownloader(){

    }
    public static FileDownloader getInstance()
    {
        if (fileDownloader == null)
        {
            fileDownloader = new FileDownloader();
        }
        return fileDownloader;
    }


    public void downloadAshkenazAndSfard(Context context){
        File fileFolder = getAppSpecificStorageDir(context, getHazan(Noosach.ASHKENAZ));
        ittaiRef.listAll().addOnSuccessListener(new OnSuccessListener<ListResult>() {
            @Override
            public void onSuccess(ListResult listResult) {
                for(StorageReference ref: listResult.getItems()){
                    File file = new File(fileFolder, ref.getName());
                    if(!file.exists()){
                        ref.getFile(file)
                                .addOnSuccessListener(taskSnapshot -> Log.i("SUCCES", ref.getName()))
                                .addOnFailureListener(e -> Log.e("FAILURE", "DAMN"));
                    }else{
                        Log.i("EXISTS", ref.getName());
                    }
                }
            }

        })
        .addOnFailureListener(new OnFailureListener() {
            public void onFailure(@NonNull Exception e) {
                StorageException error = (StorageException)e;
                switch (error.getErrorCode()) {
                    case StorageException.ERROR_QUOTA_EXCEEDED:
                        //TODO: present message that quota passed and to try again tommorow.
                        break;
                    default:
                        //TODO: present message that error occured, maybe check internet connection
                }
            }
        });
    }

    public void donwloadEMAndMoroco(Context context){
        File fileFolder = getAppSpecificStorageDir(context, getHazan(Noosach.EM));
        zivRef.listAll().addOnCompleteListener(new OnCompleteListener<ListResult>() {
            @Override
            public void onComplete(@NonNull Task<ListResult> task) {

                for(StorageReference ref: task.getResult().getItems()){
                    File file = new File(fileFolder, ref.getName());
                    if(!file.exists()) {
                        ref.getFile(file)
                                .addOnSuccessListener(taskSnapshot -> Log.i("SUCCES", String.valueOf(taskSnapshot.getTotalByteCount())))
                                .addOnFailureListener(e -> Log.e("FAILURE", "DAMN"));
                    }else{
                        Log.i("EXISTS", ref.getName());
                    }
                }
            }
        });
    }

    @Nullable
    public File getAppSpecificStorageDir(Context context, String albumName) {
        // Get the pictures directory that's inside the app-specific directory on
        // external storage.
        File file = new File(context.getExternalFilesDir(
                Environment.DIRECTORY_MUSIC), albumName);
        if (file == null || !file.mkdirs()) {
            Log.e("EERERERER", "Directory not created");
        }
        return file;
    }

    Boolean checkIfDirectoryExists(Context context, Noosach noosach){
        File file = null;
        switch (noosach){
            case ASHKENAZ:
                file = new File(context.getExternalFilesDir(
                        Environment.DIRECTORY_MUSIC), getHazan(Noosach.ASHKENAZ));
                break;
            case EM:
                file = new File(context.getExternalFilesDir(
                        Environment.DIRECTORY_MUSIC), getHazan(Noosach.EM));
                break;
        }

        return file == null || !file.mkdirs();
        //TODO : add test to make sure the directory is indeed full
    }


    public String getHazan(Noosach noosach){
        switch (noosach){
            case ASHKENAZ:
                return "Ittai";
            case SFARD:
                return "Ittai";
            case EM:
                return "Ziv";
            case Morocco:
                return "Ziv";
            default:
                return "Ittai";
        }
    }


}