package com.folhadeponto.app;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import androidx.core.content.FileProvider;
import com.getcapacitor.BridgeActivity;
import java.io.File;
import java.io.FileOutputStream;

public class MainActivity extends BridgeActivity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // A WebView do Android não baixa arquivos pelo link de download da
        // página. Esta ponte recebe o PDF e a cópia dos dados gerados na
        // tela e abre a tela de compartilhar/guardar do próprio Android.
        getBridge().getWebView().addJavascriptInterface(new FileShareBridge(), "FolhaPontoAndroid");
    }

    public class FileShareBridge {

        @JavascriptInterface
        public boolean shareFile(String filename, String mimeType, String base64Content) {
            try {
                String safeName = filename.replaceAll("[^A-Za-z0-9._-]", "_");
                if (safeName.isEmpty()) {
                    safeName = "folha-de-ponto";
                }
                File sharedDir = new File(getCacheDir(), "shared");
                if (!sharedDir.exists() && !sharedDir.mkdirs()) {
                    return false;
                }
                File file = new File(sharedDir, safeName);
                byte[] bytes = Base64.decode(base64Content, Base64.DEFAULT);
                try (FileOutputStream out = new FileOutputStream(file)) {
                    out.write(bytes);
                }
                Uri uri = FileProvider.getUriForFile(
                        MainActivity.this,
                        getPackageName() + ".fileprovider",
                        file);
                Intent sendIntent = new Intent(Intent.ACTION_SEND);
                sendIntent.setType(mimeType == null || mimeType.isEmpty()
                        ? "application/octet-stream" : mimeType);
                sendIntent.putExtra(Intent.EXTRA_STREAM, uri);
                sendIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                Intent chooser = Intent.createChooser(sendIntent, safeName);
                runOnUiThread(() -> startActivity(chooser));
                return true;
            } catch (Exception e) {
                return false;
            }
        }
    }
}
