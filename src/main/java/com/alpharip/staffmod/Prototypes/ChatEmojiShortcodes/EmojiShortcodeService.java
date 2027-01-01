package com.alpharip.staffmod.chatemojishortcodes;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/** Application service for definitions, settings and explicit text parsing. */
public final class EmojiShortcodeService {
    private final EmojiShortcodeRepository repository;
    private final EmojiShortcodeParser parser;
    private final EmojiShortcodeValidator validator;
    private EmojiShortcodeSettings settings;
    public EmojiShortcodeService(){this(new InMemoryEmojiShortcodeRepository(),new EmojiShortcodeParser(),new EmojiShortcodeValidator(),EmojiShortcodeSettings.defaults());}
    public EmojiShortcodeService(EmojiShortcodeRepository repository,EmojiShortcodeParser parser,EmojiShortcodeValidator validator,EmojiShortcodeSettings settings){
        if(repository==null||parser==null||validator==null||settings==null)throw new IllegalArgumentException("Dependencies cannot be null");
        this.repository=repository;this.parser=parser;this.validator=validator;this.settings=settings;
    }
    public synchronized void setEnabled(boolean enabled){settings=settings.withEnabled(enabled);}
    public synchronized void setSettings(EmojiShortcodeSettings value){if(value==null)throw new IllegalArgumentException("settings cannot be null");settings=value;}
    public synchronized EmojiShortcodeSettings getSettings(){return settings;}
    public synchronized EmojiShortcode add(String key,String value){return add(key,value,"",EmojiShortcodeCategory.CUSTOM);}
    public synchronized EmojiShortcode add(String key,String value,String description,EmojiShortcodeCategory category){
        String error=validator.validateDefinition(key,value);if(!error.isEmpty())throw new IllegalArgumentException(error);
        EmojiShortcode definition=new EmojiShortcode(key,value,description,category);repository.put(definition);return definition;
    }
    public synchronized boolean remove(String key){return repository.remove(key);}
    public synchronized void clear(){repository.clear();}
    public synchronized List<EmojiShortcode> getDefinitions(){return repository.snapshot();}
    public synchronized EmojiShortcodeParseResult parse(String input){
        Map<String,EmojiShortcode> definitions=new LinkedHashMap<String,EmojiShortcode>();
        for(EmojiShortcode value:repository.snapshot())definitions.put(value.getKey(),value);
        return parser.parse(input,Collections.unmodifiableMap(definitions),settings);
    }
}