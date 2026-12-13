package vn.hanhtrinhvodao.app
import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import android.webkit.CookieManager
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.FrameLayout
class MainActivity : Activity() {
 private lateinit var web: WebView
 private val gameUrl="https://nrogame1ok-source.github.io/hanh-trinh-vo-dao/"
 @SuppressLint("SetJavaScriptEnabled")
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
  window.statusBarColor=Color.BLACK; window.navigationBarColor=Color.BLACK; immersive()
  web=WebView(this)
  web.setBackgroundColor(Color.rgb(8,11,18))
  web.settings.javaScriptEnabled=true; web.settings.domStorageEnabled=true
  web.settings.databaseEnabled=true; web.settings.loadsImagesAutomatically=true
  web.settings.useWideViewPort=true; web.settings.loadWithOverviewMode=true
  web.settings.setSupportZoom(false); web.settings.builtInZoomControls=false
  web.settings.displayZoomControls=false; web.settings.mediaPlaybackRequiresUserGesture=false
  web.settings.javaScriptCanOpenWindowsAutomatically=false; web.settings.setSupportMultipleWindows(false)
  web.settings.allowFileAccess=false; web.settings.allowContentAccess=false
  web.settings.mixedContentMode=android.webkit.WebSettings.MIXED_CONTENT_NEVER_ALLOW
  CookieManager.getInstance().setAcceptCookie(true)
  CookieManager.getInstance().setAcceptThirdPartyCookies(web,true)
  web.webChromeClient=WebChromeClient()
  web.webViewClient=object:WebViewClient(){
   override fun shouldOverrideUrlLoading(v:WebView?,r:WebResourceRequest?):Boolean {
    val u=r?.url?:return false; val h=u.host.orEmpty()
    if(u.scheme=="https" && (h=="nrogame1ok-source.github.io" || h.endsWith(".supabase.co"))) return false
    if(u.scheme=="https" || u.scheme=="http"){ startActivity(Intent(Intent.ACTION_VIEW,u)); return true }
    return true
   }
  }
  val root=FrameLayout(this); root.setBackgroundColor(Color.BLACK)
  root.addView(web,FrameLayout.LayoutParams(-1,-1)); setContentView(root)
  if(savedInstanceState==null) web.loadUrl(gameUrl) else web.restoreState(savedInstanceState)
 }
 private fun immersive(){ @Suppress("DEPRECATION") window.decorView.systemUiVisibility=(View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or View.SYSTEM_UI_FLAG_LAYOUT_STABLE or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION) }
 override fun onWindowFocusChanged(f:Boolean){ super.onWindowFocusChanged(f); if(f) immersive() }
 override fun onSaveInstanceState(out:Bundle){ web.saveState(out); super.onSaveInstanceState(out) }
 @Deprecated("Deprecated in Android") override fun onBackPressed(){ if(::web.isInitialized && web.canGoBack()) web.goBack() else super.onBackPressed() }
 override fun onDestroy(){ if(::web.isInitialized){web.stopLoading();web.destroy()}; super.onDestroy() }
}