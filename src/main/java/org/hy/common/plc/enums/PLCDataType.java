package org.hy.common.plc.enums;





/**
 * 寄存器的数据类型
 *
 * @author      ZhengWei(HY)
 * @createDate  2024-05-14
 * @version     v1.0
 *              v2.0  2026-09-21  添加：32位毫秒时间
 *              v3.0  2026-11-20  添加：GBK中文字符串
 */
public enum PLCDataType
{
    
    Bool   ("DBool"    ,"BOOL"    ,"X" ,"布尔"           ,1),
                                 
    Byte   ("DByte"    ,"BYTE"    ,"B" ,"8位字节"        ,1),
                                 
    Word   ("DWord"    ,"WORD"    ,"W" ,"16位字"         ,2),
                                 
    DWord  ("DDWord"   ,"DWORD"   ,"D" ,"32位双字"       ,4),
                                 
    SInt   ("DSInt"    ,"SINT"    ,"B" ,"8位有符号整数"   ,1),
                                 
    USInt  ("DUSInt"   ,"USINT"   ,"B" ,"8位无符号的整数" ,1),
                                 
    Int    ("DInt"     ,"INT"     ,"W" ,"16位有符号整数"  ,2),
                                 
    DInt   ("DDInt"    ,"DINT"    ,"D" ,"32位有符号整数"  ,4),
                                 
    UDInt  ("DUDInt"   ,"UDINT"   ,"D" ,"32位无符号整数"  ,4),
                                 
    Real   ("DReal"    ,"REAL"    ,"D" ,"32位浮点"       ,4),
                                 
    LReal  ("DLReal"   ,"LREAL"   ,"X" ,"64位双精度浮点"  ,8),
    
    String ("DString"  ,"STRING"  ,"X" ,"字符串Ascii"    ,0),
    
    GBK    ("DGBK"     ,"GBK"     ,"B" ,"字符串GBK中文"   ,0),
    
    WString("DWString" ,"WSTRING" ,"X" ,"字符串Unicode"  ,0),
    
    Time   ("DTime"    ,"TIME"    ,"D" ,"32位毫秒时间"    ,4 ),
    
    ;
    
    
    
    /** 值 */
    private String  value;
    
    /** PLC编码 */
    private String  code;
    
    /** PLC地址中代号。参考 S7Tag */
    private String  tag;
    
    /** 描述 */
    private String  comment;
    
    /** 所需的内存数量8位几个 */
    private Integer amount;
    
    
    
    /**
     * 数值转为常量
     * 
     * @author      ZhengWei(HY)
     * @createDate  2025-02-11
     * @version     v1.0
     *
     * @param i_Value
     * @return
     */
    public static PLCDataType get(String i_Value)
    {
        if ( i_Value == null )
        {
            return null;
        }
        
        String v_Value = i_Value.trim();
        for (PLCDataType v_Enum : PLCDataType.values())
        {
            if ( v_Enum.value.equalsIgnoreCase(v_Value) )
            {
                return v_Enum;
            }
        }
        
        return null;
    }
    
    
    
    /**
     * PLC编码转为常量
     * 
     * @author      ZhengWei(HY)
     * @createDate  2025-03-25
     * @version     v1.0
     *
     * @param i_Code
     * @return
     */
    public static PLCDataType getCode(String i_Code)
    {
        if ( i_Code == null )
        {
            return null;
        }
        
        String v_Code = i_Code.trim();
        for (PLCDataType v_Enum : PLCDataType.values())
        {
            if ( v_Enum.code.equalsIgnoreCase(v_Code) )
            {
                return v_Enum;
            }
        }
        
        return null;
    }
    
    
    
    PLCDataType(String i_Value ,String i_Code ,String i_Tag ,String i_Comment ,int i_Amount)
    {
        this.value   = i_Value;
        this.code    = i_Code;
        this.tag     = i_Tag;
        this.comment = i_Comment;
        this.amount  = i_Amount;
    }

    
    
    /**
     * 获取：值
     */
    public String getValue()
    {
        return value;
    }



    /**
     * 获取：PLC编码
     */
    public String getCode()
    {
        return code;
    }



    /**
     * 获取：PLC地址中代号。参考 S7Tag
     */
    public String getTag()
    {
        return tag;
    }

    
    
    /**
     * 获取：描述
     */
    public String getComment()
    {
        return comment;
    }



    /**
     * 获取：所需的内存数量8位几个
     */
    public Integer getAmount()
    {
        return amount;
    }



    public String toString()
    {
        return this.value + "";
    }
    
}
