package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f3 implements x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MessageLite f18461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q4 f18462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i1 f18464d;

    public f3(q4 q4Var, i1 i1Var, MessageLite messageLite) {
        this.f18462b = q4Var;
        ((k1) i1Var).getClass();
        this.f18463c = messageLite instanceof GeneratedMessageLite.ExtendableMessage;
        this.f18464d = i1Var;
        this.f18461a = messageLite;
    }

    @Override // com.google.protobuf.x3
    public final void a(Object obj, Object obj2) {
        y3.l(this.f18462b, obj, obj2);
        if (this.f18463c) {
            ((k1) this.f18464d).getClass();
            v1 v1Var = ((GeneratedMessageLite.ExtendableMessage) obj2).extensions;
            if (v1Var.f18593a.isEmpty()) {
                return;
            }
            ((GeneratedMessageLite.ExtendableMessage) obj).ensureExtensionsAreMutable().n(v1Var);
        }
    }

    @Override // com.google.protobuf.x3
    public final void b(Object obj) {
        ((r4) this.f18462b).getClass();
        ((GeneratedMessageLite) obj).unknownFields.makeImmutable();
        ((k1) this.f18464d).getClass();
        ((GeneratedMessageLite.ExtendableMessage) obj).extensions.m();
    }

    @Override // com.google.protobuf.x3
    public final boolean c(Object obj) {
        ((k1) this.f18464d).getClass();
        return ((GeneratedMessageLite.ExtendableMessage) obj).extensions.j();
    }

    @Override // com.google.protobuf.x3
    public final Object d() {
        MessageLite messageLite = this.f18461a;
        return messageLite instanceof GeneratedMessageLite ? ((GeneratedMessageLite) messageLite).newMutableInstance() : messageLite.newBuilderForType().buildPartial();
    }

    @Override // com.google.protobuf.x3
    public final void e(Object obj, b0 b0Var, ExtensionRegistryLite extensionRegistryLite) {
        q4 q4Var = this.f18462b;
        UnknownFieldSetLite unknownFieldSetLiteA = q4Var.a(obj);
        i1 i1Var = this.f18464d;
        ((k1) i1Var).getClass();
        v1 v1VarEnsureExtensionsAreMutable = ((GeneratedMessageLite.ExtendableMessage) obj).ensureExtensionsAreMutable();
        while (b0Var.a() != Integer.MAX_VALUE) {
            try {
                b0 b0Var2 = b0Var;
                ExtensionRegistryLite extensionRegistryLite2 = extensionRegistryLite;
                if (!k(b0Var2, extensionRegistryLite2, i1Var, v1VarEnsureExtensionsAreMutable, q4Var, unknownFieldSetLiteA)) {
                    break;
                }
                b0Var = b0Var2;
                extensionRegistryLite = extensionRegistryLite2;
            } finally {
                ((GeneratedMessageLite) obj).unknownFields = unknownFieldSetLiteA;
            }
        }
    }

    @Override // com.google.protobuf.x3
    public final void f(MessageLite messageLite, l5 l5Var) {
        ((k1) this.f18464d).getClass();
        Iterator itL = ((GeneratedMessageLite.ExtendableMessage) messageLite).extensions.l();
        while (itL.hasNext()) {
            Map.Entry entry = (Map.Entry) itL.next();
            FieldSet$FieldDescriptorLite fieldSet$FieldDescriptorLite = (FieldSet$FieldDescriptorLite) entry.getKey();
            if (fieldSet$FieldDescriptorLite.getLiteJavaType() != WireFormat.JavaType.MESSAGE || fieldSet$FieldDescriptorLite.isRepeated() || fieldSet$FieldDescriptorLite.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof l2) {
                ((l0) l5Var).h(fieldSet$FieldDescriptorLite.getNumber(), ((LazyField) ((l2) entry).f18532a.getValue()).toByteString());
            } else {
                ((l0) l5Var).h(fieldSet$FieldDescriptorLite.getNumber(), entry.getValue());
            }
        }
        ((r4) this.f18462b).getClass();
        ((GeneratedMessageLite) messageLite).unknownFields.writeAsMessageSetTo(l5Var);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d5 A[EDGE_INSN: B:48:0x00d5->B:36:0x00d5 BREAK  A[LOOP:1: B:18:0x0076->B:26:0x00a7], SYNTHETIC] */
    @Override // com.google.protobuf.x3
    public final void g(Object obj, byte[] bArr, int i4, int i10, g gVar) throws InvalidProtocolBufferException {
        f3 f3Var = this;
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = generatedMessageLite.unknownFields;
        if (unknownFieldSetLiteNewInstance == UnknownFieldSetLite.getDefaultInstance()) {
            unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
            generatedMessageLite.unknownFields = unknownFieldSetLiteNewInstance;
        }
        UnknownFieldSetLite unknownFieldSetLite = unknownFieldSetLiteNewInstance;
        v1 v1VarEnsureExtensionsAreMutable = ((GeneratedMessageLite.ExtendableMessage) obj).ensureExtensionsAreMutable();
        int iW = i4;
        GeneratedMessageLite.GeneratedExtension generatedExtension = null;
        while (iW < i10) {
            GeneratedMessageLite.GeneratedExtension generatedExtensionFindLiteExtensionByNumber = generatedExtension;
            int iR = h.r(bArr, iW, gVar);
            int i11 = gVar.f18466a;
            ExtensionRegistryLite extensionRegistryLite = gVar.f18469d;
            int i12 = WireFormat.MESSAGE_SET_ITEM_TAG;
            MessageLite messageLite = f3Var.f18461a;
            i1 i1Var = f3Var.f18464d;
            int i13 = 2;
            if (i11 == i12) {
                int i14 = 0;
                ByteString byteString = null;
                while (iR < i10) {
                    iR = h.r(bArr, iR, gVar);
                    int i15 = gVar.f18466a;
                    int tagFieldNumber = WireFormat.getTagFieldNumber(i15);
                    int tagWireType = WireFormat.getTagWireType(i15);
                    if (tagFieldNumber != i13) {
                        if (tagFieldNumber == 3) {
                            if (generatedExtensionFindLiteExtensionByNumber != null) {
                                iR = h.e(q3.f18556c.a(generatedExtensionFindLiteExtensionByNumber.getMessageDefaultInstance().getClass()), bArr, iR, i10, gVar);
                                v1VarEnsureExtensionsAreMutable.p(generatedExtensionFindLiteExtensionByNumber.descriptor, gVar.f18468c);
                            } else if (tagWireType == 2) {
                                iR = h.a(bArr, iR, gVar);
                                byteString = (ByteString) gVar.f18468c;
                            } else if (i15 == WireFormat.MESSAGE_SET_ITEM_END_TAG) {
                                break;
                            } else {
                                iR = h.w(i15, bArr, iR, i10, gVar);
                            }
                        } else {
                            if (i15 == WireFormat.MESSAGE_SET_ITEM_END_TAG) {
                                break;
                                break;
                            }
                            iR = h.w(i15, bArr, iR, i10, gVar);
                        }
                    } else if (tagWireType == 0) {
                        iR = h.r(bArr, iR, gVar);
                        i14 = gVar.f18466a;
                        ((k1) i1Var).getClass();
                        generatedExtensionFindLiteExtensionByNumber = extensionRegistryLite.findLiteExtensionByNumber(messageLite, i14);
                    } else {
                        if (i15 == WireFormat.MESSAGE_SET_ITEM_END_TAG) {
                            break;
                            break;
                        }
                        iR = h.w(i15, bArr, iR, i10, gVar);
                    }
                    i13 = 2;
                }
                if (byteString != null) {
                    unknownFieldSetLite.storeField(WireFormat.makeTag(i14, 2), byteString);
                }
                f3Var = this;
                iW = iR;
            } else if (WireFormat.getTagWireType(i11) == 2) {
                int tagFieldNumber2 = WireFormat.getTagFieldNumber(i11);
                ((k1) i1Var).getClass();
                generatedExtensionFindLiteExtensionByNumber = extensionRegistryLite.findLiteExtensionByNumber(messageLite, tagFieldNumber2);
                if (generatedExtensionFindLiteExtensionByNumber != null) {
                    iW = h.e(q3.f18556c.a(generatedExtensionFindLiteExtensionByNumber.getMessageDefaultInstance().getClass()), bArr, iR, i10, gVar);
                    v1VarEnsureExtensionsAreMutable.p(generatedExtensionFindLiteExtensionByNumber.descriptor, gVar.f18468c);
                } else {
                    iW = h.p(i11, bArr, iR, i10, unknownFieldSetLite, gVar);
                }
            } else {
                iW = h.w(i11, bArr, iR, i10, gVar);
            }
            generatedExtension = generatedExtensionFindLiteExtensionByNumber;
        }
        if (iW != i10) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    @Override // com.google.protobuf.x3
    public final int h(GeneratedMessageLite generatedMessageLite) {
        ((r4) this.f18462b).getClass();
        int iHashCode = generatedMessageLite.unknownFields.hashCode();
        if (!this.f18463c) {
            return iHashCode;
        }
        ((k1) this.f18464d).getClass();
        return ((GeneratedMessageLite.ExtendableMessage) generatedMessageLite).extensions.f18593a.hashCode() + (iHashCode * 53);
    }

    @Override // com.google.protobuf.x3
    public final boolean i(GeneratedMessageLite generatedMessageLite, GeneratedMessageLite generatedMessageLite2) {
        r4 r4Var = (r4) this.f18462b;
        r4Var.getClass();
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
        r4Var.getClass();
        if (!unknownFieldSetLite.equals(generatedMessageLite2.unknownFields)) {
            return false;
        }
        if (!this.f18463c) {
            return true;
        }
        k1 k1Var = (k1) this.f18464d;
        k1Var.getClass();
        v1 v1Var = ((GeneratedMessageLite.ExtendableMessage) generatedMessageLite).extensions;
        k1Var.getClass();
        return v1Var.equals(((GeneratedMessageLite.ExtendableMessage) generatedMessageLite2).extensions);
    }

    @Override // com.google.protobuf.x3
    public final int j(AbstractMessageLite abstractMessageLite) {
        ((r4) this.f18462b).getClass();
        int serializedSizeAsMessageSet = ((GeneratedMessageLite) abstractMessageLite).unknownFields.getSerializedSizeAsMessageSet();
        if (!this.f18463c) {
            return serializedSizeAsMessageSet;
        }
        ((k1) this.f18464d).getClass();
        return ((GeneratedMessageLite.ExtendableMessage) abstractMessageLite).extensions.g() + serializedSizeAsMessageSet;
    }

    public final boolean k(b0 b0Var, ExtensionRegistryLite extensionRegistryLite, i1 i1Var, v1 v1Var, q4 q4Var, UnknownFieldSetLite unknownFieldSetLite) throws InvalidProtocolBufferException {
        int i4 = b0Var.f18403b;
        int i10 = WireFormat.MESSAGE_SET_ITEM_TAG;
        MessageLite messageLite = this.f18461a;
        if (i4 != i10) {
            if (WireFormat.getTagWireType(i4) != 2) {
                return b0Var.y();
            }
            int tagFieldNumber = WireFormat.getTagFieldNumber(i4);
            k1 k1Var = (k1) i1Var;
            k1Var.getClass();
            GeneratedMessageLite.GeneratedExtension generatedExtensionFindLiteExtensionByNumber = extensionRegistryLite.findLiteExtensionByNumber(messageLite, tagFieldNumber);
            if (generatedExtensionFindLiteExtensionByNumber == null) {
                return q4Var.b(unknownFieldSetLite, b0Var, 0);
            }
            k1Var.getClass();
            v1Var.p(generatedExtensionFindLiteExtensionByNumber.descriptor, b0Var.o(generatedExtensionFindLiteExtensionByNumber.getMessageDefaultInstance().getClass(), extensionRegistryLite));
            return true;
        }
        GeneratedMessageLite.GeneratedExtension generatedExtensionFindLiteExtensionByNumber2 = null;
        ByteString byteStringE = null;
        int uInt32 = 0;
        while (b0Var.a() != Integer.MAX_VALUE) {
            int i11 = b0Var.f18403b;
            if (i11 == WireFormat.MESSAGE_SET_TYPE_ID_TAG) {
                b0Var.x(0);
                uInt32 = b0Var.f18402a.readUInt32();
                ((k1) i1Var).getClass();
                generatedExtensionFindLiteExtensionByNumber2 = extensionRegistryLite.findLiteExtensionByNumber(messageLite, uInt32);
            } else if (i11 == WireFormat.MESSAGE_SET_MESSAGE_TAG) {
                if (generatedExtensionFindLiteExtensionByNumber2 != null) {
                    ((k1) i1Var).getClass();
                    v1Var.p(generatedExtensionFindLiteExtensionByNumber2.descriptor, b0Var.o(generatedExtensionFindLiteExtensionByNumber2.getMessageDefaultInstance().getClass(), extensionRegistryLite));
                } else {
                    byteStringE = b0Var.e();
                }
            } else if (!b0Var.y()) {
                break;
            }
        }
        if (b0Var.f18403b != WireFormat.MESSAGE_SET_ITEM_END_TAG) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        if (byteStringE != null) {
            if (generatedExtensionFindLiteExtensionByNumber2 != null) {
                ((k1) i1Var).getClass();
                MessageLite.Builder builderNewBuilderForType = generatedExtensionFindLiteExtensionByNumber2.getMessageDefaultInstance().newBuilderForType();
                CodedInputStream codedInputStreamNewCodedInput = byteStringE.newCodedInput();
                builderNewBuilderForType.mergeFrom(codedInputStreamNewCodedInput, extensionRegistryLite);
                v1Var.p(generatedExtensionFindLiteExtensionByNumber2.descriptor, builderNewBuilderForType.buildPartial());
                codedInputStreamNewCodedInput.checkLastTagWas(0);
                return true;
            }
            ((r4) q4Var).getClass();
            unknownFieldSetLite.storeField(WireFormat.makeTag(uInt32, 2), byteStringE);
        }
        return true;
    }
}
