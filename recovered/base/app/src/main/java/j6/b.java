package j6;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import cf.nh;
import cf.t5;
import cf.x5;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.services.core.device.MimeTypes;
import g6.o;
import g6.p;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;
import sg.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f24840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p6.m f24841c;

    public /* synthetic */ b(Uri uri, p6.m mVar, int i4) {
        this.f24839a = i4;
        this.f24840b = uri;
        this.f24841c = mVar;
    }

    /* JADX WARN: Code duplicated, block: B:87:0x01f7  */
    @Override // j6.g
    public final Object a(ag.c cVar) throws XmlPullParserException, IOException {
        InputStream inputStreamOpenInputStream;
        List<String> pathSegments;
        int size;
        Bundle bundle;
        Integer numA0;
        Drawable drawable;
        int i4 = this.f24839a;
        Uri uri = this.f24840b;
        p6.m mVar = this.f24841c;
        boolean z2 = true;
        switch (i4) {
            case 0:
                String strS0 = wf.m.s0(wf.m.g0(1, uri.getPathSegments()), "/", null, null, null, 62);
                return new m(new p(ph.b.c(ph.b.j(mVar.f29703a.getAssets().open(strS0))), new g6.a()), t6.e.b(MimeTypeMap.getSingleton(), strS0), g6.f.f22072c);
            case 1:
                ContentResolver contentResolver = mVar.f29703a.getContentResolver();
                if (kotlin.jvm.internal.m.a(uri.getAuthority(), "com.android.contacts") && kotlin.jvm.internal.m.a(uri.getLastPathSegment(), "display_photo")) {
                    AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
                    inputStreamOpenInputStream = assetFileDescriptorOpenAssetFileDescriptor != null ? assetFileDescriptorOpenAssetFileDescriptor.createInputStream() : null;
                    if (inputStreamOpenInputStream == null) {
                        throw new IllegalStateException(("Unable to find a contact photo associated with '" + uri + "'.").toString());
                    }
                } else if (Build.VERSION.SDK_INT >= 29 && kotlin.jvm.internal.m.a(uri.getAuthority(), "media") && (size = (pathSegments = uri.getPathSegments()).size()) >= 3 && kotlin.jvm.internal.m.a(pathSegments.get(size - 3), MimeTypes.BASE_TYPE_AUDIO) && kotlin.jvm.internal.m.a(pathSegments.get(size - 2), "albums")) {
                    q6.g gVar = mVar.f29706d;
                    t5 t5Var = gVar.f30363a;
                    q6.a aVar = t5Var instanceof q6.a ? (q6.a) t5Var : null;
                    if (aVar != null) {
                        int i10 = aVar.f30352h;
                        t5 t5Var2 = gVar.f30364b;
                        q6.a aVar2 = t5Var2 instanceof q6.a ? (q6.a) t5Var2 : null;
                        if (aVar2 != null) {
                            int i11 = aVar2.f30352h;
                            bundle = new Bundle(1);
                            bundle.putParcelable("android.content.extra.SIZE", new Point(i10, i11));
                        } else {
                            bundle = null;
                        }
                    } else {
                        bundle = null;
                    }
                    AssetFileDescriptor assetFileDescriptorOpenTypedAssetFile = contentResolver.openTypedAssetFile(uri, "image/*", bundle, null);
                    inputStreamOpenInputStream = assetFileDescriptorOpenTypedAssetFile != null ? assetFileDescriptorOpenTypedAssetFile.createInputStream() : null;
                    if (inputStreamOpenInputStream == null) {
                        throw new IllegalStateException(("Unable to find a music thumbnail associated with '" + uri + "'.").toString());
                    }
                } else {
                    inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    if (inputStreamOpenInputStream == null) {
                        throw new IllegalStateException(("Unable to open '" + uri + "'.").toString());
                    }
                }
                return new m(new p(ph.b.c(ph.b.j(inputStreamOpenInputStream)), new g6.a()), contentResolver.getType(uri), g6.f.f22072c);
            default:
                String authority = uri.getAuthority();
                if (authority != null) {
                    String str = sg.k.s0(authority) ? null : authority;
                    if (str != null) {
                        String str2 = (String) wf.m.u0(uri.getPathSegments());
                        if (str2 == null || (numA0 = r.a0(str2)) == null) {
                            throw new IllegalStateException("Invalid android.resource URI: " + uri);
                        }
                        int iIntValue = numA0.intValue();
                        Context context = mVar.f29703a;
                        Resources resources = str.equals(context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(str);
                        TypedValue typedValue = new TypedValue();
                        resources.getValue(iIntValue, typedValue, true);
                        CharSequence charSequence = typedValue.string;
                        String strB = t6.e.b(MimeTypeMap.getSingleton(), charSequence.subSequence(sg.k.u0(charSequence, '/', 0, 6), charSequence.length()).toString());
                        if (!kotlin.jvm.internal.m.a(strB, "text/xml")) {
                            TypedValue typedValue2 = new TypedValue();
                            return new m(new p(ph.b.c(ph.b.j(resources.openRawResource(iIntValue, typedValue2))), new o(typedValue2.density)), strB, g6.f.f22072c);
                        }
                        if (str.equals(context.getPackageName())) {
                            drawable = x5.g(context, iIntValue);
                            if (drawable == null) {
                                throw new IllegalStateException(l.c.e(iIntValue, "Invalid resource ID: ").toString());
                            }
                        } else {
                            XmlResourceParser xml = resources.getXml(iIntValue);
                            int next = xml.next();
                            while (next != 2 && next != 1) {
                                next = xml.next();
                            }
                            if (next != 2) {
                                throw new XmlPullParserException("No start tag found.");
                            }
                            Resources.Theme theme = context.getTheme();
                            ThreadLocal threadLocal = w2.k.f34519a;
                            drawable = resources.getDrawable(iIntValue, theme);
                            if (drawable == null) {
                                throw new IllegalStateException(l.c.e(iIntValue, "Invalid resource ID: ").toString());
                            }
                        }
                        if (!(drawable instanceof VectorDrawable) && !(drawable instanceof n5.a)) {
                            z2 = false;
                        }
                        if (z2) {
                            drawable = new BitmapDrawable(context.getResources(), nh.c(drawable, mVar.f29704b, mVar.f29706d, mVar.f29707e, mVar.f29708f));
                        }
                        return new d(drawable, z2, g6.f.f22072c);
                    }
                }
                throw new IllegalStateException("Invalid android.resource URI: " + uri);
        }
    }
}
