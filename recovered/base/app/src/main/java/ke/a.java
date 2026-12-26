package ke;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.device.MimeTypes;
import java.util.Collections;
import java.util.Iterator;
import je.j;
import le.c;
import le.f;
import le.g;
import oc.b;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f25920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AudioManager f25921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f25922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f25923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f25924e;

    public a(Handler handler, Context context, b bVar, g gVar) {
        super(handler);
        this.f25920a = context;
        this.f25921b = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.f25922c = bVar;
        this.f25923d = gVar;
    }

    public final float a() {
        AudioManager audioManager = this.f25921b;
        int streamVolume = audioManager.getStreamVolume(3);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        this.f25922c.getClass();
        if (streamMaxVolume <= 0 || streamVolume <= 0) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float f10 = streamVolume / streamMaxVolume;
        if (f10 > 1.0f) {
            return 1.0f;
        }
        return f10;
    }

    public final void b() {
        float f10 = this.f25924e;
        g gVar = this.f25923d;
        gVar.f26643a = f10;
        if (gVar.f26646d == null) {
            gVar.f26646d = c.f26636c;
        }
        Iterator it = Collections.unmodifiableCollection(gVar.f26646d.f26638b).iterator();
        while (it.hasNext()) {
            ne.a aVar = ((j) it.next()).f25007e;
            f.f26641a.a(aVar.e(), "setDeviceVolume", Float.valueOf(f10), aVar.f28453a);
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z2) {
        super.onChange(z2);
        float fA = a();
        if (fA != this.f25924e) {
            this.f25924e = fA;
            b();
        }
    }
}
