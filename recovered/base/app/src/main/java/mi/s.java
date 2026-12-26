package mi;

import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public enum s {
    /* JADX INFO: Fake field, exist only in values array */
    LOWER_ALPHA("a-z", 13),
    /* JADX INFO: Fake field, exist only in values array */
    UPPER_ALPHA("A-Z", 13),
    /* JADX INFO: Fake field, exist only in values array */
    DIGITS("0-9", 13),
    /* JADX INFO: Fake field, exist only in values array */
    ARRAY_END("]", 28, 10),
    /* JADX INFO: Fake field, exist only in values array */
    ARRAY_TABLE_END("]]", 12),
    /* JADX INFO: Fake field, exist only in values array */
    INLINE_TABLE_END("}", 37),
    /* JADX INFO: Fake field, exist only in values array */
    DOT(".", 5),
    /* JADX INFO: Fake field, exist only in values array */
    DASH("-", 31),
    /* JADX INFO: Fake field, exist only in values array */
    PLUS("+", 32),
    /* JADX INFO: Fake field, exist only in values array */
    COLON(":", 33),
    /* JADX INFO: Fake field, exist only in values array */
    EQUALS("=", 6),
    /* JADX INFO: Fake field, exist only in values array */
    COMMA("a comma", 4),
    /* JADX INFO: Fake field, exist only in values array */
    Z("Z", 34),
    /* JADX INFO: Fake field, exist only in values array */
    APOSTROPHE("'", 8),
    /* JADX INFO: Fake field, exist only in values array */
    QUOTATION_MARK("\"", 7),
    /* JADX INFO: Fake field, exist only in values array */
    TRIPLE_APOSTROPHE("'''", 2),
    /* JADX INFO: Fake field, exist only in values array */
    TRIPLE_QUOTATION_MARK("\"\"\"", 1),
    /* JADX INFO: Fake field, exist only in values array */
    CHARACTER("a character", 30, 3),
    /* JADX INFO: Fake field, exist only in values array */
    NUMBER("a number", 18, 21, 20, 19, 22, 23, 24),
    /* JADX INFO: Fake field, exist only in values array */
    BOOLEAN("a boolean", 25, 26),
    /* JADX INFO: Fake field, exist only in values array */
    DATETIME("a date/time", 36),
    /* JADX INFO: Fake field, exist only in values array */
    TIME("a time", 35),
    /* JADX INFO: Fake field, exist only in values array */
    ARRAY("an array", 27),
    /* JADX INFO: Fake field, exist only in values array */
    INLINE_TABLE("a table", 29),
    /* JADX INFO: Fake field, exist only in values array */
    TABLE("a table key", 9, 11),
    /* JADX INFO: Fake field, exist only in values array */
    NEWLINE("a newline", 16),
    /* JADX INFO: Fake field, exist only in values array */
    EOF("end-of-input", -1),
    /* JADX INFO: Fake field, exist only in values array */
    NULL("NULL", 0, 14, 15, 17);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BitSet f28232b = new BitSet(ni.a.f28477u.f31683d + 1);

    s(String str, int... iArr) {
        this.f28231a = str;
        for (int i4 : iArr) {
            this.f28232b.set(i4 + 1);
        }
    }
}
