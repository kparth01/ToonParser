package com.atechjoint.toon.parser;

import com.atechjoint.toon.model.ParseContext;
import com.atechjoint.toon.model.ParseResult;
import com.atechjoint.toon.utils.Utils;

import java.util.List;

public class ParseEngine {

    private final NodeDispatcher dispatcher = new NodeDispatcher();

    public ParseResult parse(Object input) {
        ParseContext context = new ParseContext();
        boolean nonUniformRoot = Utils.checkIfArrayIsNonUniform(List.of(input));
        dispatcher.dispatch(input, context, 0, 0, nonUniformRoot, false, true);
        return new ParseResult(context.getOutput());
    }

    public ParseResult parse(List<?> input) {
        ParseContext context = new ParseContext();
        boolean nonUniformRoot = Utils.checkIfArrayIsNonUniform(List.of(input));
        dispatcher.dispatch(input, context, 0, 0, nonUniformRoot, false, true);
        return new ParseResult(context.getOutput());
    }

}
