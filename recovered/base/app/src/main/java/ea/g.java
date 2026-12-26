package ea;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.util.Log;
import com.fatfrog.mchost.R;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkServiceFactory;
import com.journeyapps.barcodescanner.CaptureActivity;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements s9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f20776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f20777b;

    public /* synthetic */ g(Context context, boolean z2) {
        this.f20776a = context;
        this.f20777b = z2;
    }

    public void a() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
        mediaPlayer.setOnCompletionListener(new md.c());
        mediaPlayer.setOnErrorListener(new md.d());
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.f20776a.getResources().openRawResourceFd(R.raw.zxing_beep);
            try {
                mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                assetFileDescriptorOpenRawResourceFd.close();
                mediaPlayer.setVolume(0.1f, 0.1f);
                mediaPlayer.prepare();
                mediaPlayer.start();
            } catch (Throwable th2) {
                assetFileDescriptorOpenRawResourceFd.close();
                throw th2;
            }
        } catch (IOException e10) {
            Log.w("g", e10);
            mediaPlayer.reset();
            mediaPlayer.release();
        }
    }

    @Override // s9.c
    public Object zza() {
        return HsdpDeepLinkServiceFactory.lambda$createInternal$0(this.f20776a, this.f20777b);
    }

    public g(CaptureActivity captureActivity) {
        this.f20777b = true;
        captureActivity.setVolumeControlStream(3);
        this.f20776a = captureActivity.getApplicationContext();
    }
}
