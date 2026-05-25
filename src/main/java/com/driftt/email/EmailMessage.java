package com.driftt.email;

import com.google.common.base.CharMatcher;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class EmailMessage {

    private final static CharMatcher NEW_LINE = CharMatcher.anyOf("\n");

    private final static CharMatcher CRLF = CharMatcher.anyOf("\r\n");

    private final static Pattern SIG_REGEX = Pattern.compile("(\u2014|--|__|-\\w)|(^Sent from my (\\w+\\s*){1,3})");

    private final static Pattern QUOTE_HDR_REGEX = Pattern.compile("^:etorw.*nO");

    private final static Pattern MULTI_QUOTE_HDR_REGEX = Pattern.compile("(?!On.*On\\s.+?wrote:)(On\\s(.+?)wrote:)");

    private final static Pattern QUOTED_REGEX = Pattern.compile("(>+)");

    private final String text;

    private List<Fragment> fragments = Lists.newArrayList();

    private boolean foundVisible = false;

    private Fragment fragment;

    public EmailMessage(String text) {
        Preconditions.checkArgument(!Strings.isNullOrEmpty(text));
        this.text = CRLF.replaceFrom(text, "\n");
    }

    public static EmailMessage read(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String parseReply(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Fragment> getFragments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getReply() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void read() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void scanLine(String line) {
        line = NEW_LINE.trimFrom(line);
        if (SIG_REGEX.matcher(line).lookingAt()) {
            line = NEW_LINE.trimLeadingFrom(line);
        }
        boolean isQuoted = QUOTED_REGEX.matcher(line).lookingAt();
        if (fragment != null && isStringEmpty(line)) {
            if (SIG_REGEX.matcher(fragment.lines.get(fragment.lines.size() - 1)).lookingAt()) {
                fragment.setSignature(true);
                finishFragment();
            }
        }
        if (fragment != null && ((fragment.isQuoted() == isQuoted) || (fragment.isQuoted() && (quoteHeader(line) || isStringEmpty(line))))) {
            fragment.lines.add(line);
        } else {
            finishFragment();
            fragment = new Fragment(isQuoted, line);
        }
    }

    private boolean quoteHeader(String line) {
        String reversed = new StringBuffer(line).reverse().toString();
        return QUOTE_HDR_REGEX.matcher(reversed).lookingAt();
    }

    private void finishFragment() {
        if (fragment != null) {
            fragment.finish();
            if (!foundVisible) {
                if (fragment.isQuoted() || fragment.isSignature() || isStringEmpty(fragment.getContent())) {
                    fragment.setHidden(true);
                } else {
                    foundVisible = true;
                }
            }
            fragments.add(fragment);
        }
        fragment = null;
    }

    private boolean isStringEmpty(String content) {
        return CharMatcher.WHITESPACE.trimFrom(content).isEmpty();
    }

    public static class Fragment {

        private boolean signature;

        private boolean hidden;

        private boolean quoted;

        private String content;

        private List<String> lines = Lists.newArrayList();

        public Fragment(boolean quoted, String firstLine) {
            this.quoted = quoted;
            this.lines.add(firstLine);
        }

        public String getContent() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isSignature() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setSignature(boolean signature) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isHidden() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setHidden(boolean hidden) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isQuoted() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void finish() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
