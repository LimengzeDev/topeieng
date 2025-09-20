package com.tpln.enbook.base.utils;

import com.tpln.enbook.readBook.bean.KnowledgeModel.KnowledgeBean;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class KnowledgeDataUtils {
    private static final int MIN_CLICK_DELAY_TIME2s = 2000;
    private static ArrayList<String> bookList = new ArrayList();
    private static boolean havaKnowledge = false;
    private static String json = "";
    private static List<KnowledgeBean> knowLedgeBeans;
    private static ArrayList<Map<String, String>> knowledgeList = new ArrayList();
    private static long lastClickTime2s;
    private static ArrayList<Integer> sentenceCount = new ArrayList();

    public static List<KnowledgeBean> getDataBean() {
        return null;
    }

    public static boolean getHavaKnowledge() {
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0002
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public static boolean getIsKnowledge(java.lang.String r6, java.lang.String r7) {
        /*
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.base.utils.KnowledgeDataUtils.getIsKnowledge(java.lang.String, java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:3:0x0002
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public static java.util.ArrayList<java.util.Map<java.lang.String, java.lang.String>> getKnowledgeList(java.lang.String r9) {
        /*
        r0 = 0;	 Catch:{ Exception -> 0x00f0 }
        return r0;	 Catch:{ Exception -> 0x00f0 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.base.utils.KnowledgeDataUtils.getKnowledgeList(java.lang.String):java.util.ArrayList<java.util.Map<java.lang.String, java.lang.String>>");
    }

    public static boolean isFastClick2s() {
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:3:0x0002
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public static boolean isKnowledgeDetails(java.lang.String r6, java.lang.String r7) {
        /*
        r0 = 0;
        return r0;	 Catch:{ Exception -> 0x009d }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.base.utils.KnowledgeDataUtils.isKnowledgeDetails(java.lang.String, java.lang.String):boolean");
    }

    public static void setAgainData() {
    }

    public static void setBookList(ArrayList<String> arrayList) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public static void setDataBean(java.lang.String r2) {
        /*
        return;	 Catch:{ Exception -> 0x0016 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.base.utils.KnowledgeDataUtils.setDataBean(java.lang.String):void");
    }

    public static void setHavaKnowledge(boolean z) {
    }
}