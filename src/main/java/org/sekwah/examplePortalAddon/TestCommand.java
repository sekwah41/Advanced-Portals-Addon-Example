package org.sekwah.examplePortalAddon;

import com.sekwah.advancedportals.core.commands.SubCommand;
import com.sekwah.advancedportals.core.connector.containers.CommandSenderContainer;

import java.util.List;

public class TestCommand implements SubCommand {


    @Override
    public void onCommand(CommandSenderContainer commandSenderContainer, String[] strings) {
        commandSenderContainer.sendMessage("Test command executed! Arguments: " + String.join(", ", strings));
    }

    @Override
    public boolean hasPermission(CommandSenderContainer commandSenderContainer) {
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSenderContainer commandSenderContainer, String[] strings) {
        return null;
    }

    @Override
    public String getBasicHelpText() {
        return "Executes a test command. You can provide any arguments you like.";
    }

    @Override
    public String getDetailedHelpText() {
        return "Executes a test command. This is just an example to show how to create a custom portal command. You can provide any arguments you like, and they will be displayed in the message.";
    }
}
