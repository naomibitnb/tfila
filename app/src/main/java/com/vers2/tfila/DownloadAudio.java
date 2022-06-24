package com.vers2.tfila;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.Toast;

import com.google.android.play.core.assetpacks.AssetPackLocation;
import com.google.android.play.core.assetpacks.AssetPackManager;
import com.google.android.play.core.assetpacks.AssetPackManagerFactory;
import com.google.android.play.core.assetpacks.AssetPackState;
import com.google.android.play.core.assetpacks.AssetPackStateUpdateListener;
import com.google.android.play.core.assetpacks.AssetPackStates;
import com.google.android.play.core.assetpacks.model.AssetPackStatus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DownloadAudio extends ActivityAncester{
    CheckBox ashkenaz_sfard_checkbox;
    CheckBox em_moroco_checkbox;
    AssetPackManager assetPackManager;
    AssetPackStateUpdateListener assetPackStateUpdateListenerIttai;
    AssetPackStateUpdateListener assetPackStateUpdateListenerZiv;

    boolean waitForWifiConfirmationShown = false;
    List<String> assetPackList;
//    PackageManager manager = this.getPackageManager();
    tfilaApp app;
    Button downloadBtn;
    Button skipBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_download_audio);
        app = (tfilaApp) getApplicationContext();

        assetPackManager = AssetPackManagerFactory.getInstance(getApplicationContext());
        assetPackList = new ArrayList<>();

        ashkenaz_sfard_checkbox = findViewById(R.id.ashkenaz_sfard);
        em_moroco_checkbox = findViewById(R.id.em_moroco);
        downloadBtn = findViewById(R.id.accept_button);
        skipBtn = findViewById(R.id.skip_btn);


        ashkenaz_sfard_checkbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked){
                    downloadBtn.setEnabled(true);
                }
                else{
                    if (!em_moroco_checkbox.isChecked()){
                        downloadBtn.setEnabled(false);
                    }
                }
            }
        });
        em_moroco_checkbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked){
                    downloadBtn.setEnabled(true);
                }
                else{
                    if (!ashkenaz_sfard_checkbox.isChecked()){
                        downloadBtn.setEnabled(false);
                    }
                }
            }
        });

        if(savedInstanceState!= null){
            ashkenaz_sfard_checkbox.setChecked(savedInstanceState.getBoolean("a_s_checked", false));
            em_moroco_checkbox.setChecked(savedInstanceState.getBoolean("a_s_checked", false));
        }


        downloadBtn.setOnClickListener(v -> {
            app.info.sp.edit().putString("visited_download_audio", "true").apply();
            downloadAudio();
            skipBtn.setEnabled(false);
        });

        skipBtn.setOnClickListener(v -> {
            app.info.sp.edit().putString("visited_download_audio", "true").apply();
            downloadAudio();
            Intent intent = new Intent(DownloadAudio.this, OpeningMenu.class);
            startActivity(intent);
            this.finish();
        });

        assetPackStateUpdateListenerIttai = defineAssetPackStateUpdateListener("ittai");
        assetPackStateUpdateListenerZiv = defineAssetPackStateUpdateListener("ziv");
    }

    private void initOnDemandAsset(String assetName){ // todo: probably redundent
        String assetPath = getAbsoluteAssetPath(assetName);
        if(assetPath == null){
            getPackStates(assetName);
        }
        if(assetPath!=null){
        }
    }

    private void getPackStates(String assetName){
        assetPackManager.getPackStates(Collections.singletonList(assetName))
                .addOnCompleteListener(task -> {
                    AssetPackStates assetPackStates;
                    try{
                        assetPackStates = task.getResult();
                        AssetPackState assetPackState = assetPackStates.packStates().get(assetName);
                        if(assetPackState != null){
                            if(assetPackState.status() == AssetPackStatus.WAITING_FOR_WIFI){
                                if(assetPackState.totalBytesToDownload() > 0){
                                    if(assetPackState.totalBytesToDownload()/(1024*1024)>=150){
                                        showWifiConfirmationDialog(assetName);
                                    }
                                    else{
                                        registerListener(assetName);
                                    }
                                }
                            }
                        }
                        Log.d("DOWNLOAD_STATUS", "status: " + assetPackState.status() +
                                ", name: " + assetPackState.name() +
                                ", errorCode: " + assetPackState.errorCode() +
                                ", bytesDownloaded: " + assetPackState.bytesDownloaded() +
                                ", totalBytesToDownload: " + assetPackState.totalBytesToDownload() +
                                ", transferProgressPercentage: " + assetPackState.transferProgressPercentage());
                    }
                    catch (Exception e){
//                            dialog.hideProgresDialog();
                        Log.d("DownloadAudio", e.getMessage());
                    }
                });
    }

    private void showWifiConfirmationDialog(String assetName){
        // dialog.gideProgresDialog();
        if(!waitForWifiConfirmationShown){
            assetPackManager.showCellularDataConfirmation(DownloadAudio.this)
                    .addOnSuccessListener(resultCode -> {
                        if(resultCode == RESULT_OK){
                            Log.d("DOWNLOAD_DATA_RESULT", "Confirmation dialog has been accepted.");
                            registerListener(assetName);
                        }
                        else if(resultCode == RESULT_CANCELED){
                            Log.d("DOWNLOAD_DATA_RESULT", "Confirmation dialog has been denied by the user.");
                            Toast.makeText(getApplicationContext(), "Please Connect to Wifi to begin app files to download", Toast.LENGTH_SHORT).show();
                        }
                    });
            waitForWifiConfirmationShown = true;
        }
    }



    @Override
    protected void onDestroy() {
        super.onDestroy();
        assetPackManager.unregisterListener(assetPackStateUpdateListenerIttai);
        assetPackManager.unregisterListener(assetPackStateUpdateListenerZiv);

    }

    private void downloadAudio(){
        if(ashkenaz_sfard_checkbox.isChecked()){
            if(app.info.sp.getString("ittai"+ app.versionCode,"false").equals("false")) registerListener("ittai");
        }
        if(em_moroco_checkbox.isChecked()){
            if(app.info.sp.getString("ziv"+ app.versionCode,"false").equals("false")) registerListener("ziv");
        }

//        Intent intent = new Intent(this, OpeningMenu.class);
//
//        startActivity(intent);
//        finish();
    }

    private void registerListener(String assetName){
//        showProgresDialog();
        String assetPackPath = getAbsoluteAssetPath(assetName);

            switch (assetName){
                case "ittai":
                    assetPackManager.registerListener(assetPackStateUpdateListenerIttai);
                    break;
                case "ziv":
                    assetPackManager.registerListener(assetPackStateUpdateListenerZiv);
                    break;
            }
            if(!assetPackList.contains(assetName)){
                assetPackList.add(assetName);
            }
        assetPackManager.fetch(assetPackList);
//            initOnDemandAsset(assetName);

    }

    private void downloadPAD(){
    }



    public boolean CheckIfAssetHasBeenDownloaded(String assetName){
        return assetPackManager.getPackLocation(assetName) != null;
    }

    public com.google.android.play.core.assetpacks.AssetPackLocation getLocalPackLocation(String assetName){
        return assetPackManager.getPackLocation(assetName);
    }

    public String getAbsoluteAssetPath(String assetName){
        AssetPackLocation packLocation = assetPackManager.getPackLocation(assetName);
        if(packLocation == null){
            return null; // asset path hasn't been downloaded (or hasn't finished).
        }

        String assetsFolderPath = packLocation.assetsPath();
        Log.i("ASSET_FOLDER_PATH", assetsFolderPath);
        return assetsFolderPath; //todo: might need the next line, should check when testing
//        return assetsFolderPath+"/"+ assetName;
    }

    private AssetPackStateUpdateListener defineAssetPackStateUpdateListener(String assetName){
        return state -> {
            switch (state.status()) {
                case AssetPackStatus.PENDING:
                    Log.i("ASSET_PACK_STATUS", "PENDING");
                    break;
                case AssetPackStatus.DOWNLOADING:
                    long downloaded = state.bytesDownloaded();
                    long totalSize = state.totalBytesToDownload();
                    double percent = 100.0 * downloaded / totalSize;

                    Log.i("ASSET_PACK_STATUS", "DOWNLOADING: PercentDone=" + String.format("%.2f", percent));
                    break;
                case AssetPackStatus.TRANSFERRING:
                    // 100% downloaded and assets are being transferred.
                    // Notify user to wait until transfer is complete.
                    Log.i("ASSET_PACK_STATUS", "TRANSFERRING");
                    break;
                case AssetPackStatus.COMPLETED:
                    // Asset pack is ready to use.
                    // initFastFollow() or initOnDemand()
                    Log.i("ASSET_PACK_STATUS", "COMPLETED");
                    Log.i("ASSET_FOLDER_PATH", getAbsoluteAssetPath(assetName));
                    app.info.sp.edit().putString(assetName+ app.versionCode, "true").apply();
                    app.info.sp.edit().putString("ittai_asset_path", getAbsoluteAssetPath("ittai")).apply();

                    Intent intent = new Intent(DownloadAudio.this, OpeningMenu.class);
                    startActivity(intent);
                    this.finish();
                    break;
                case AssetPackStatus.CANCELED:
                    // Request canceled. Notify user.
                    Log.i("ASSET_PACK_STATUS", "CANCELED");

                    break;
                case AssetPackStatus.FAILED:
                    // Request failed. Notify user.

                    Log.i("ASSET_PACK_STATUS", "FAILED");

                    break;
                case AssetPackStatus.NOT_INSTALLED:
                    // Asset pack is not downloaded yet.
                    Log.i("ASSET_PACK_STATUS", "NOT_INSTALLED");

                    break;
                case AssetPackStatus.UNKNOWN:
                    // The Asset pack state is unknown
                    Log.i("ASSET_PACK_STATUS", "UNKNOWN");

                    break;
                case AssetPackStatus.WAITING_FOR_WIFI:
//                    showWifiConfirmationDialog();
                    Log.i("ASSET_PACK_STATUS", "WAITING_FOR_WIFI");
                    break;
            }
        };
    }
 }
