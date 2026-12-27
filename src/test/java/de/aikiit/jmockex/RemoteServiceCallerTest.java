/**
 * Test Examples,  Copyright (C) 2016  P.Ottlinger
 * <p>
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 * <p>
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * <p>
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package de.aikiit.jmockex;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RemoteServiceCallerTest {

    @Mock
    private RemoteServiceCaller.RemoteService remoteService;

    @InjectMocks
    private RemoteServiceCaller caller;

    @Captor
    private ArgumentCaptor<Long> timestampCaptor;

    @Test
    public void argumentCaptor() {
        final long timestamp = 1_700_000_000_123L;
        when(remoteService.convert(anyLong())).thenReturn("converted");

        final String converted = caller.serviceCall(timestamp);

        verify(remoteService).convert(timestampCaptor.capture());
        assertEquals(timestamp, timestampCaptor.getValue());
        assertEquals("converted", converted);
    }

    @Test
    public void usesDefaultRemoteService() {
        assertEquals("alonglongway:42", new RemoteServiceCaller().serviceCall(42L));
    }
}
