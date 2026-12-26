package com.google.android.gms.internal.measurement;

import android.accounts.Account;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pe implements cf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17550a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f17553d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f17552c = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final se f17551b = new se();

    public pe(jb jbVar) {
        this.f17550a = jbVar.f17363b;
    }

    @Override // com.google.android.gms.internal.measurement.cf
    public final ve a(Uri uri) throws ue, androidx.datastore.preferences.protobuf.l {
        if (h(uri)) {
            throw new ue("Android backend cannot perform remote operations without a remote backend");
        }
        File fileB = qg.b(g(uri));
        return new ve(new FileInputStream(fileB), fileB);
    }

    @Override // com.google.android.gms.internal.measurement.cf
    public final boolean b(Uri uri) throws ue {
        if (h(uri)) {
            throw new ue("Android backend cannot perform remote operations without a remote backend");
        }
        return qg.b(g(uri)).exists();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:54:0x0110  */
    /* JADX WARN: Code duplicated, block: B:58:0x0117 A[Catch: all -> 0x012a, TryCatch #1 {all -> 0x012a, blocks: (B:56:0x0113, B:58:0x0117, B:61:0x012c, B:62:0x012e), top: B:82:0x0113 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x013a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.measurement.cf
    public final File c(Uri uri) throws IOException {
        File externalFilesDir;
        Account account;
        File file;
        String str;
        if (h(uri)) {
            throw new IOException("operation is not permitted in other authorities.");
        }
        Context context = this.f17550a;
        if (!uri.getScheme().equals(AndroidStaticDeviceInfoDataSource.PLATFORM_ANDROID)) {
            throw new androidx.datastore.preferences.protobuf.l("Scheme must be 'android'");
        }
        if (uri.getPathSegments().isEmpty()) {
            throw new androidx.datastore.preferences.protobuf.l(String.format("Path must start with a valid logical location: %s", uri));
        }
        if (!TextUtils.isEmpty(uri.getQuery())) {
            throw new androidx.datastore.preferences.protobuf.l("Did not expect uri to have query");
        }
        ArrayList arrayList = new ArrayList(uri.getPathSegments());
        String str2 = (String) arrayList.get(0);
        switch (str2.hashCode()) {
            case -1820761141:
                if (str2.equals("external")) {
                    externalFilesDir = context.getExternalFilesDir(null);
                    file = new File(externalFilesDir, TextUtils.join(File.separator, arrayList.subList(1, arrayList.size())));
                    if (!za.i(context)) {
                        synchronized (this.f17552c) {
                            try {
                                if (this.f17553d == null) {
                                    this.f17553d = fb.c(context.createDeviceProtectedStorageContext()).getParentFile().getAbsolutePath();
                                }
                                str = this.f17553d;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                            break;
                        }
                        if (!file.getAbsolutePath().startsWith(str)) {
                            throw new ue("Cannot access credential-protected data from direct boot");
                        }
                    }
                    return file;
                }
                throw new androidx.datastore.preferences.protobuf.l(String.format("Path must start with a valid logical location: %s", uri));
            case 94416770:
                if (str2.equals("cache")) {
                    externalFilesDir = context.getCacheDir();
                    file = new File(externalFilesDir, TextUtils.join(File.separator, arrayList.subList(1, arrayList.size())));
                    if (!za.i(context)) {
                        synchronized (this.f17552c) {
                            if (this.f17553d == null) {
                                this.f17553d = fb.c(context.createDeviceProtectedStorageContext()).getParentFile().getAbsolutePath();
                            }
                            str = this.f17553d;
                            if (!file.getAbsolutePath().startsWith(str)) {
                                throw new ue("Cannot access credential-protected data from direct boot");
                            }
                        }
                    }
                    return file;
                }
                throw new androidx.datastore.preferences.protobuf.l(String.format("Path must start with a valid logical location: %s", uri));
            case 97434231:
                if (str2.equals("files")) {
                    externalFilesDir = fb.c(context);
                    file = new File(externalFilesDir, TextUtils.join(File.separator, arrayList.subList(1, arrayList.size())));
                    if (!za.i(context)) {
                        synchronized (this.f17552c) {
                            if (this.f17553d == null) {
                                this.f17553d = fb.c(context.createDeviceProtectedStorageContext()).getParentFile().getAbsolutePath();
                            }
                            str = this.f17553d;
                            if (!file.getAbsolutePath().startsWith(str)) {
                                throw new ue("Cannot access credential-protected data from direct boot");
                            }
                        }
                    }
                    return file;
                }
                throw new androidx.datastore.preferences.protobuf.l(String.format("Path must start with a valid logical location: %s", uri));
            case 835260319:
                if (str2.equals("managed")) {
                    File file2 = new File(fb.c(context), "managed");
                    if (arrayList.size() >= 3) {
                        try {
                            String str3 = (String) arrayList.get(2);
                            Account account2 = oe.f17523a;
                            if ("shared".equals(str3)) {
                                account = oe.f17523a;
                            } else {
                                int iIndexOf = str3.indexOf(58);
                                h.e(iIndexOf >= 0, "Malformed account", new Object[0]);
                                account = new Account(str3.substring(iIndexOf + 1), str3.substring(0, iIndexOf));
                            }
                            if (!oe.f17523a.equals(account)) {
                                throw new androidx.datastore.preferences.protobuf.l("AccountManager cannot be null");
                            }
                        } catch (IllegalArgumentException e10) {
                            throw new androidx.datastore.preferences.protobuf.l(e10);
                        }
                    }
                    externalFilesDir = file2;
                    file = new File(externalFilesDir, TextUtils.join(File.separator, arrayList.subList(1, arrayList.size())));
                    if (!za.i(context)) {
                        synchronized (this.f17552c) {
                            if (this.f17553d == null) {
                                this.f17553d = fb.c(context.createDeviceProtectedStorageContext()).getParentFile().getAbsolutePath();
                            }
                            str = this.f17553d;
                            if (!file.getAbsolutePath().startsWith(str)) {
                                throw new ue("Cannot access credential-protected data from direct boot");
                            }
                        }
                    }
                    return file;
                }
                throw new androidx.datastore.preferences.protobuf.l(String.format("Path must start with a valid logical location: %s", uri));
            case 988548496:
                if (str2.equals("directboot-cache")) {
                    externalFilesDir = context.createDeviceProtectedStorageContext().getCacheDir();
                    file = new File(externalFilesDir, TextUtils.join(File.separator, arrayList.subList(1, arrayList.size())));
                    if (!za.i(context)) {
                        synchronized (this.f17552c) {
                            if (this.f17553d == null) {
                                this.f17553d = fb.c(context.createDeviceProtectedStorageContext()).getParentFile().getAbsolutePath();
                            }
                            str = this.f17553d;
                            if (!file.getAbsolutePath().startsWith(str)) {
                                throw new ue("Cannot access credential-protected data from direct boot");
                            }
                        }
                    }
                    return file;
                }
                throw new androidx.datastore.preferences.protobuf.l(String.format("Path must start with a valid logical location: %s", uri));
            case 991565957:
                if (str2.equals("directboot-files")) {
                    externalFilesDir = context.createDeviceProtectedStorageContext().getFilesDir();
                    file = new File(externalFilesDir, TextUtils.join(File.separator, arrayList.subList(1, arrayList.size())));
                    if (!za.i(context)) {
                        synchronized (this.f17552c) {
                            if (this.f17553d == null) {
                                this.f17553d = fb.c(context.createDeviceProtectedStorageContext()).getParentFile().getAbsolutePath();
                            }
                            str = this.f17553d;
                            if (!file.getAbsolutePath().startsWith(str)) {
                                throw new ue("Cannot access credential-protected data from direct boot");
                            }
                        }
                    }
                    return file;
                }
                throw new androidx.datastore.preferences.protobuf.l(String.format("Path must start with a valid logical location: %s", uri));
            default:
                throw new androidx.datastore.preferences.protobuf.l(String.format("Path must start with a valid logical location: %s", uri));
        }
    }

    @Override // com.google.android.gms.internal.measurement.cf
    public final OutputStream d(Uri uri) {
        return this.f17551b.d(g(uri));
    }

    @Override // com.google.android.gms.internal.measurement.cf
    public final void e(Uri uri) throws IOException {
        this.f17551b.e(g(uri));
    }

    @Override // com.google.android.gms.internal.measurement.cf
    public final void f(Uri uri, Uri uri2) throws IOException {
        this.f17551b.f(g(uri), g(uri2));
    }

    public final Uri g(Uri uri) throws IOException {
        if (h(uri)) {
            throw new androidx.datastore.preferences.protobuf.l("Operation across authorities is not allowed.");
        }
        File fileC = c(uri);
        Uri.Builder builderPath = new Uri.Builder().scheme("file").authority("").path("/");
        la.d dVar = la.g.f26565b;
        ea.z.d(4, "initialCapacity");
        builderPath.path(fileC.getAbsolutePath());
        return builderPath.encodedFragment(ze.a(la.g.i(new Object[4], 0))).build();
    }

    public final boolean h(Uri uri) {
        return (TextUtils.isEmpty(uri.getAuthority()) || this.f17550a.getPackageName().equals(uri.getAuthority())) ? false : true;
    }

    @Override // com.google.android.gms.internal.measurement.cf
    public final String zzc() {
        return AndroidStaticDeviceInfoDataSource.PLATFORM_ANDROID;
    }
}
