package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ke {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ke f4157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ke f4158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ke f4159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ke f4160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ke f4161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ ke[] f4162f;

    static {
        ke keVar = new ke("RELEVANCE", 0);
        f4157a = keVar;
        ke keVar2 = new ke("POPULAR", 1);
        f4158b = keVar2;
        ke keVar3 = new ke("DOWNLOADS", 2);
        f4159c = keVar3;
        ke keVar4 = new ke("NEWEST", 3);
        f4160d = keVar4;
        ke keVar5 = new ke("UPDATED", 4);
        f4161e = keVar5;
        ke[] keVarArr = {keVar, keVar2, keVar3, keVar4, keVar5};
        f4162f = keVarArr;
        j3.h(keVarArr);
    }

    public static ke valueOf(String str) {
        return (ke) Enum.valueOf(ke.class, str);
    }

    public static ke[] values() {
        return (ke[]) f4162f.clone();
    }
}
