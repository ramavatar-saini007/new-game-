import React from 'react';
import type { CharacterDef } from '../game/store';

interface CharacterPreviewProps {
  character: CharacterDef;
  size?: number;
}

export const CharacterPreview: React.FC<CharacterPreviewProps> = ({ character, size = 56 }) => {
  return (
    <svg
      width={size}
      height={size}
      viewBox="0 0 32 32"
      shapeRendering="crispEdges"
      aria-label={character.nameEn}
      className="shrink-0"
    >
      {/* Flowing scarf tail */}
      <rect x="2" y="13" width="6" height="4" fill={character.scarfColor} />
      <rect x="0" y="15" width="4" height="3" fill={character.scarfColor} />
      {/* Body */}
      <rect x="8" y="4" width="18" height="20" fill={character.bodyColor} />
      <rect x="8" y="20" width="18" height="4" fill={character.shadowColor} />
      {/* Scarf collar */}
      <rect x="8" y="15" width="18" height="4" fill={character.scarfColor} />
      {/* Eyes */}
      <rect x="13" y="8" width="3" height="5" fill={character.eyeColor} />
      <rect x="20" y="8" width="3" height="5" fill={character.eyeColor} />
      {/* Boots */}
      <rect x="9" y="24" width="6" height="4" fill={character.bootColor} />
      <rect x="19" y="24" width="6" height="4" fill={character.bootColor} />
    </svg>
  );
};
