package r9;

import v8.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f31514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f31515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d[] f31516c;

    static {
        d dVar = new d("GET_CREDENTIAL", 1L);
        f31514a = dVar;
        d dVar2 = new d("CREDENTIAL_REGISTRY", 1L);
        d dVar3 = new d("CLEAR_REGISTRY", 2L);
        d dVar4 = new d("CLEAR_CREATION_OPTIONS", 1L);
        d dVar5 = new d("CLEAR_CREDENTIAL_STATE", 1L);
        f31515b = dVar5;
        f31516c = new d[]{dVar, dVar2, dVar3, dVar4, dVar5, new d("CREATE_CREDENTIAL", 3L), new d("REGISTER_CREATION_OPTIONS", 1L), new d("REGISTER_EXPORT", 1L), new d("IMPORT_CREDENTIALS", 1L), new d("SIGNAL_CREDENTIAL_STATE", 1L), new d("CLEAR_EXPORT", 1L), new d("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new d("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new d("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }
}
