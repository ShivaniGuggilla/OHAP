import React from "react";
import Slider from "react-slick";
import "slick-carousel/slick/slick.css";
import "slick-carousel/slick/slick-theme.css";
import bg1 from "../../assets/images/img1.jpg";
import bg2 from "../../assets/images/img2.jpg";
import bg3 from "../../assets/images/img3.jpg";
import bg4 from "../../assets/images/img4.jpg";
import bg5 from "../../assets/images/img5.jpg";

const images = [bg1, bg2, bg3, bg4, bg5];

const HeroSlider = () => {
  const settings = {
    infinite: true,
    speed: 5000,
    autoplay: true,
    autoplayspeed: 15000,
  };
  return (
    <Slider {...settings} className='hero-slider'>
      {images.map((img, index) => (
        <div key={index} className='slide'>
          <img src={img} alt={`Slide ${index + 1}`} className='slide-image' />
        </div>
      ))}
    </Slider>
  );
};

export default HeroSlider;
