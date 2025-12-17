package com.xworkz.storedataapp.file.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Data
public class FileDTO {
    private int fileId;
    private String fileName;
    private String fileSize;

}
