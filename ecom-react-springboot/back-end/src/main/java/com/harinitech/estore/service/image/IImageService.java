package com.harinitech.estore.service.image;
import org.springframework.web.multipart.MultipartFile;

import com.harinitech.estore.dtos.ImageDto;
import com.harinitech.estore.model.Image;

import java.util.List;

public interface IImageService {
    Image getImageById(Long imageId);
    void deleteImageById(Long imageId);
    void updateImage(MultipartFile file, Long imageId);
    List<ImageDto> saveImages(Long productId, List<MultipartFile> files);

}
