// src/android/SafeInsets.java
package com.custom.plugins;

import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CallbackContext;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import androidx.core.view.WindowInsetsCompat;
import android.os.Build;
import android.view.View;
import android.util.DisplayMetrics;

public class SafeInsets extends CordovaPlugin {
    @Override
    public boolean execute(String action, JSONArray args, CallbackContext callbackContext) throws JSONException {
        if (action.equals("get")) {
            this.getSafeInsets(callbackContext);
            return true;
        }
        return false;
    }

    private void getSafeInsets(final CallbackContext callbackContext) {
        cordova.getActivity().runOnUiThread(() -> {
            View decorView = cordova.getActivity().getWindow().getDecorView();
            if (decorView != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                WindowInsetsCompat insetsCompat = WindowInsetsCompat.toWindowInsetsCompat(decorView.getRootWindowInsets());
                androidx.core.graphics.Insets insets = insetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());

                // Get the screen's density factor
                DisplayMetrics displayMetrics = cordova.getActivity().getResources().getDisplayMetrics();
                float density = displayMetrics.density;

                try {
                    JSONObject result = new JSONObject();
                    // Divide each raw pixel value by the density to get CSS pixels
                    result.put("top", insets.top / density);
                    result.put("bottom", insets.bottom / density);
                    result.put("left", insets.left / density);
                    result.put("right", insets.right / density);
                    callbackContext.success(result);
                } catch (JSONException e) {
                    callbackContext.error("Failed to create JSON object for insets.");
                }
            } else {
                callbackContext.error("Could not get window insets. Requires Android API 23+.");
            }
        });
    }
}