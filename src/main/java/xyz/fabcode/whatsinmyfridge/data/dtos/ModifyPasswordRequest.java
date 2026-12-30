package xyz.fabcode.whatsinmyfridge.data.dtos;

public record ModifyPasswordRequest (String username, String currentPassword, String newPassword, String newPasswordConfirm){
}
