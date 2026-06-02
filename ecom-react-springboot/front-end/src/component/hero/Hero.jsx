import React, { useState } from "react";
import HeroSlider from "./HeroSlider";
import SearchBar from "../search/SearchBar";


const Hero = () => {
  const [currentSlide] = useState(0);

  return (
    <div className='hero'>
      <HeroSlider setCurrentSlide={currentSlide} />
      <div className='hero-content'>
        <h1>
          Welcome to <span className='text-primary'>E-STORE</span>
        </h1>
        <SearchBar/>
       
      </div>
    </div>
  );
};

export default Hero;
