package q4;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.google.android.gms.internal.ads.ly1;
import com.google.android.gms.internal.p000firebaseauthapi.f;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f30317f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static b f30318g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f30319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f30320b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f30321c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f30322d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ly1 f30323e;

    public b(Context context) {
        this.f30319a = context;
        this.f30323e = new ly1(this, context.getMainLooper(), 1);
    }

    public static b a(Context context) {
        b bVar;
        synchronized (f30317f) {
            try {
                if (f30318g == null) {
                    f30318g = new b(context.getApplicationContext());
                }
                bVar = f30318g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bVar;
    }

    public final boolean b(Intent intent) {
        String str;
        synchronized (this.f30320b) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f30319a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z2 = (intent.getFlags() & 8) != 0;
                if (z2) {
                    Log.v("LocalBroadcastManager", "Resolving type " + strResolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                ArrayList arrayList = (ArrayList) this.f30321c.get(intent.getAction());
                if (arrayList != null) {
                    if (z2) {
                        Log.v("LocalBroadcastManager", "Action list: " + arrayList);
                    }
                    ArrayList arrayList2 = null;
                    int i4 = 0;
                    while (i4 < arrayList.size()) {
                        a aVar = (a) arrayList.get(i4);
                        if (z2) {
                            Log.v("LocalBroadcastManager", "Matching against filter " + aVar.f30313a);
                        }
                        if (aVar.f30315c) {
                            if (z2) {
                                Log.v("LocalBroadcastManager", "  Filter's target already added");
                            }
                            arrayList = arrayList;
                        } else {
                            int iMatch = aVar.f30313a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager");
                            if (iMatch >= 0) {
                                if (z2) {
                                    Log.v("LocalBroadcastManager", "  Filter matched!  match=0x" + Integer.toHexString(iMatch));
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(aVar);
                                aVar.f30315c = true;
                            } else {
                                arrayList = arrayList;
                                if (z2) {
                                    if (iMatch == -4) {
                                        str = "category";
                                    } else if (iMatch == -3) {
                                        str = HandleInvocationsFromAdViewer.KEY_ACTION;
                                    } else if (iMatch != -2) {
                                        str = iMatch != -1 ? "unknown reason" : HandleInvocationsFromAdViewer.KEY_AD_TYPE;
                                    } else {
                                        str = "data";
                                    }
                                    Log.v("LocalBroadcastManager", "  Filter did not match: " + str);
                                }
                            }
                        }
                        i4++;
                        arrayList = arrayList;
                    }
                    if (arrayList2 != null) {
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            ((a) arrayList2.get(i10)).f30315c = false;
                        }
                        this.f30322d.add(new f(26, intent, arrayList2));
                        if (!this.f30323e.hasMessages(1)) {
                            this.f30323e.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
