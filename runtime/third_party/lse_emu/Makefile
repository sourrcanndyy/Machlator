# lse_emu - ARMv8.1 LSE atomics emulation for ARMv8.0 CPUs

CC       ?= gcc
OBJDUMP  ?= objdump
CFLAGS   ?= -O2
PREFIX   ?= /usr/local
LIBDIR   ?= $(PREFIX)/lib

TARGET   := liblse_emu.so
SRC      := lse_emu.c

ALL_CFLAGS := -shared -fPIC -march=armv8-a -mno-outline-atomics -Wall -Wextra -Wno-unused-parameter $(CFLAGS)
ALL_LDFLAGS := -Wl,-z,now,-z,max-page-size=65536 $(LDFLAGS)

.PHONY: all install uninstall clean

all: $(TARGET)

$(TARGET): $(SRC)
	$(CC) $(ALL_CFLAGS) $(ALL_LDFLAGS) -o $@ $< -ldl

install: $(TARGET)
	install -d $(DESTDIR)$(LIBDIR)
	install -m 755 $(TARGET) $(DESTDIR)$(LIBDIR)/$(TARGET)

uninstall:
	rm -f $(DESTDIR)$(LIBDIR)/$(TARGET)

clean:
	rm -f $(TARGET)