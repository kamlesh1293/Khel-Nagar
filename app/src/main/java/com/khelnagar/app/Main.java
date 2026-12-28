package com.khelnagar.app;
import android.app.Activity;
import android.media.AudioManager;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.webkit.*;
import java.util.Locale;
public class Main extends Activity {
  WebView w; TextToSpeech tts; volatile boolean ready;
  @Override public void onCreate(Bundle b) {
    super.onCreate(b);
    setVolumeControlStream(AudioManager.STREAM_MUSIC);
    tts = new TextToSpeech(this, new TextToSpeech.OnInitListener() { public void onInit(int s) { ready = s == TextToSpeech.SUCCESS; if (ready) tts.setSpeechRate(0.85f); } });
    w = new WebView(this);
    w.setBackgroundColor(0xff8ed8ee);
    WebSettings s = w.getSettings();
    s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setMediaPlaybackRequiresUserGesture(false); s.setTextZoom(100);
    w.setWebViewClient(new WebViewClient() { @Override public boolean shouldOverrideUrlLoading(WebView v, String u) { return true; } });
    w.addJavascriptInterface(new Voice(), "AndroidTTS");
    setContentView(w);
    w.loadUrl("file:///android_asset/index.html");
  }
  public class Voice {
    @JavascriptInterface public void speak(String t, String lang, boolean flush) {
      if (!ready) return;
      int q = flush ? TextToSpeech.QUEUE_FLUSH : TextToSpeech.QUEUE_ADD;
      Locale l = Locale.forLanguageTag(lang);
      if (tts.isLanguageAvailable(l) < TextToSpeech.LANG_AVAILABLE) { if (flush) tts.stop(); return; }
      tts.setLanguage(l); tts.speak(t, q, null, "k");
    }
    @JavascriptInterface public void stop() { if (ready) tts.stop(); }
  }
  @Override public void onBackPressed() {
    w.evaluateJavascript("window.appBack?appBack():'exit'", new ValueCallback<String>() { public void onReceiveValue(String r) { if (r == null || r.contains("exit") || r.equals("null")) finish(); } });
  }
  @Override protected void onPause() { super.onPause(); if (ready) tts.stop(); w.onPause(); }
  @Override protected void onResume() { super.onResume(); w.onResume(); }
  @Override protected void onDestroy() { if (tts != null) tts.shutdown(); w.destroy(); super.onDestroy(); }
}
