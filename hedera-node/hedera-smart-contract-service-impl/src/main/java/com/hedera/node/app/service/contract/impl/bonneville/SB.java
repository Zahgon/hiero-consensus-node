// SPDX-License-Identifier: Apache-2.0
//
package com.hedera.node.app.service.contract.impl.bonneville;

/**
 * Tight/tiny StringBuilder wrapper.
 *  Short short names on purpose; so they don't obscure the printing.
 *  Can't believe this wasn't done long, long ago.
 */
// spotless:off
public final class SB {

    private final StringBuilder _sb;

    private int _indent = 0;

    public SB() {
        _sb = new StringBuilder();
    }

    public SB(String s) {
        _sb = new StringBuilder(s);
    }

    public SB p(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SB p(float s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SB p(double s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SB p(char s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SB p(int s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SB p(long s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SB p(boolean s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // 1 byte, 2 hex digits, 8 bits
    public SB hex1(int s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // 2 bytes, 4 hex digits, 16 bits, Big Endian
    public SB hex2(int s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // 4 bytes, 8 hex digits, 32 bits, Big Endian
    public SB hex4(int s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // 8 bytes, 16 hex digits, 64 bits, Big Endian
    public SB hex8(long s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Fixed width field
    public SB fix(int sz, String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public char at(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Not spelled "p" on purpose: too easy to accidentally say "p(1.0)" and
    // suddenly call the autoboxed version.
    public SB pobj(Object s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SB i(int d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SB i() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SB ip(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SB s() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Increase indentation
    public SB ii(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SB ii() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Decrease indentation
    public SB di(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SB di() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SB nl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Last printed a nl
    public boolean was_nl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Delete last char.  Useful when doing string-joins and JSON printing and an
    // extra separater char needs to be removed:
    //
    //   sb.p('[');
    //   for( Foo foo : foos )
    //     sb.p(foo).p(',');
    //   sb.unchar().p(']');  // remove extra trailing comma
    //
    public SB unchar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SB unchar(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SB setLen(int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String subString(int start, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SB clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int len() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
// spotless:on
