package com.alpharip.staffmod.auctionpricehistory;

import java.math.BigDecimal; import java.util.regex.Matcher; import java.util.regex.Pattern; import java.util.regex.PatternSyntaxException;
/** Parses only a caller-configured chat format; no server-specific syntax is assumed. */
public final class AuctionChatParser {
    public AuctionChatParseResult parse(String text,AuctionPriceParserSettings settings){
        if(text==null||settings==null)return AuctionChatParseResult.invalid("Message and parser settings are required");
        try{Matcher m=Pattern.compile(settings.getRegex()).matcher(text);if(!m.find())return AuctionChatParseResult.noMatch();
            String item=m.group(settings.getItemGroup()), price=m.group(settings.getPriceGroup()), currency=m.group(settings.getCurrencyGroup());
            if(item==null||price==null||currency==null)return AuctionChatParseResult.invalid("Required capture group is empty");
            BigDecimal amount=new BigDecimal(price.trim().replace(',','.'));
            return AuctionChatParseResult.parsed(new AuctionListing(item,amount,currency));
        }catch(PatternSyntaxException ex){return AuctionChatParseResult.invalid("Configured regular expression is invalid");}
        catch(IndexOutOfBoundsException ex){return AuctionChatParseResult.invalid("Configured capture group does not exist");}
        catch(NumberFormatException ex){return AuctionChatParseResult.invalid("Price is not a valid decimal number");}
        catch(IllegalArgumentException ex){return AuctionChatParseResult.invalid(ex.getMessage());}
    }
}
