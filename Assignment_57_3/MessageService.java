
package com.marvellous.Message;

import org.springframework.stereotype.Component;

@Component
public class MessageService
{
    public String getInfoMessage()
    {
        return "Learning Spring Boot with Marvellous!";
    }
}
