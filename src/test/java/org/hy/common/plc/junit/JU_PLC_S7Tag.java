package org.hy.common.plc.junit;

import org.apache.plc4x.java.api.model.PlcTag;
import org.apache.plc4x.java.s7.readwrite.tag.S7PlcTagHandler;
import org.apache.plc4x.java.spi.connection.PlcTagHandler;
import org.junit.Test;





/**
 * 测试单元：地址解析器的测试
 *
 * @author      ZhengWei(HY)
 * @createDate  2026-11-21
 * @version     v1.0
 */
public class JU_PLC_S7Tag
{
    
    @Test
    public void test()
    {
        String [] v_TagAddresses = new String[] {"%DB20.DBD34:DINT"
                                                ,"%DB130.DBX10:STRING(50)"
                                                ,"%DB130.DBX10:WSTRING(50)"
                                                ,"%DB130.DBB568:BYTE[100]"
                                                ,"%DB130.DBB568:ARRAY[100] OF BYTE"         // 2026-11-21 不可用，被AI欺骗了
                                                ,"%DB130.DBB568:BYTE[0..99]"                // 2026-11-21 不可用，被AI欺骗了
        };
        
        PlcTagHandler v_TagHandler = new S7PlcTagHandler();
        for (String v_TagAddress : v_TagAddresses)
        {
            PlcTag v_Tag = v_TagHandler.parseTag(v_TagAddress);
            System.out.println(v_TagAddress + " = " + v_Tag);
        }
    }
    
}
